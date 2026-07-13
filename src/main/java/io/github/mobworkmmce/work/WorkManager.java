package io.github.mobworkmmce.work;

import io.github.mobworkmmce.tile.TileWorkstation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.*;

public final class WorkManager {
    public static final WorkManager INSTANCE = new WorkManager();
    static final String TAG_WORK_UNTIL = "MobWorkMMCEUntil";
    static final String TAG_WORK_X = "MobWorkMMCEX";
    static final String TAG_WORK_Y = "MobWorkMMCEY";
    static final String TAG_WORK_Z = "MobWorkMMCEZ";
    static final String TAG_WARMUP = "MobWorkMMCEWarmup";
    static final String TAG_HURT_UNTIL = "MobWorkMMCEHurtUntil";
    /**
     * MMCE backs its idle recipe search off from 20 to 100 ticks. The lease must
     * survive that entire gap, otherwise warmup is reset between recipe checks
     * even though the mob has reached the workstation and is visibly working.
     */
    static final int LEASE_TICKS = 140;

    private WorkManager() {}

    public int requestWorkers(TileWorkstation tile, ResourceLocation type, double radius,
                              double workDistance, int warmup, int wanted) {
        World world = tile.getWorld();
        if (world == null || world.isRemote || !EntityList.isRegistered(type)) return 0;
        BlockPos pos = tile.getPos();
        AxisAlignedBB box = new AxisAlignedBB(pos).grow(radius);
        List<EntityLiving> candidates = world.getEntitiesWithinAABB(EntityLiving.class, box,
            e -> type.equals(EntityList.getKey(e)) && e.isEntityAlive());
        candidates.sort(Comparator.comparingDouble(e -> e.getDistanceSqToCenter(pos)));

        int active = 0;
        int leased = 0;
        for (EntityLiving entity : candidates) {
            if (leased >= wanted) break;
            NBTTagCompound data = entity.getEntityData();
            long now = world.getTotalWorldTime();
            if (data.getLong(TAG_HURT_UNTIL) > now) continue;
            assign(data, pos, now + LEASE_TICKS);
            leased++;
            double distanceSq = entity.getDistanceSqToCenter(pos);
            if (distanceSq <= workDistance * workDistance && data.getInteger(TAG_WARMUP) >= warmup) active++;
        }
        return active;
    }

    static void assign(NBTTagCompound data, BlockPos pos, long until) {
        if (data.getInteger(TAG_WORK_X) != pos.getX() || data.getInteger(TAG_WORK_Y) != pos.getY()
            || data.getInteger(TAG_WORK_Z) != pos.getZ()) data.setInteger(TAG_WARMUP, 0);
        data.setInteger(TAG_WORK_X, pos.getX());
        data.setInteger(TAG_WORK_Y, pos.getY());
        data.setInteger(TAG_WORK_Z, pos.getZ());
        data.setLong(TAG_WORK_UNTIL, until);
    }

    @SubscribeEvent
    public void onLivingUpdate(LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof EntityLiving)) return;
        EntityLiving entity = (EntityLiving) event.getEntityLiving();
        World world = entity.world;
        if (world.isRemote) return;
        NBTTagCompound data = entity.getEntityData();
        long now = world.getTotalWorldTime();
        if (data.getLong(TAG_WORK_UNTIL) < now || data.getLong(TAG_HURT_UNTIL) > now) {
            data.setInteger(TAG_WARMUP, 0);
            return;
        }

        BlockPos target = new BlockPos(data.getInteger(TAG_WORK_X), data.getInteger(TAG_WORK_Y), data.getInteger(TAG_WORK_Z));
        if (!world.isBlockLoaded(target) || !(world.getTileEntity(target) instanceof TileWorkstation)) {
            data.setLong(TAG_WORK_UNTIL, 0);
            data.setInteger(TAG_WARMUP, 0);
            return;
        }

        double dist = entity.getDistanceSqToCenter(target);
        if (dist > 4.75D) {
            data.setInteger(TAG_WARMUP, 0);
            entity.getNavigator().tryMoveToXYZ(target.getX() + 0.5D, target.getY(), target.getZ() + 0.5D, 1.0D);
            return;
        }

        entity.getNavigator().clearPath();
        entity.getLookHelper().setLookPosition(target.getX() + 0.5D, target.getY() + 0.65D, target.getZ() + 0.5D, 30F, 30F);
        data.setInteger(TAG_WARMUP, data.getInteger(TAG_WARMUP) + 1);
        if (entity.ticksExisted % 10 == 0) {
            entity.swingArm(EnumHand.MAIN_HAND);
            world.playSound(null, target, SoundEvents.BLOCK_WOOD_HIT, entity.getSoundCategory(), 0.35F, 0.8F + world.rand.nextFloat() * 0.25F);
            if (world instanceof WorldServer) {
                ((WorldServer) world).spawnParticle(EnumParticleTypes.CRIT,
                    target.getX() + 0.5D, target.getY() + 0.8D, target.getZ() + 0.5D,
                    2, 0.2D, 0.2D, 0.2D, 0.02D);
            }
        }
    }

    @SubscribeEvent
    public void onLivingHurt(LivingHurtEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!entity.world.isRemote) {
            NBTTagCompound data = entity.getEntityData();
            data.setLong(TAG_HURT_UNTIL, entity.world.getTotalWorldTime() + 40);
            data.setInteger(TAG_WARMUP, 0);
        }
    }
}
