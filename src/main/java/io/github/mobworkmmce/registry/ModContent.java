package io.github.mobworkmmce.registry;

import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import io.github.mobworkmmce.MobWorkMMCE;
import io.github.mobworkmmce.block.BlockWorkstation;
import io.github.mobworkmmce.recipe.RequirementTypeMobWorker;
import io.github.mobworkmmce.tile.TileWorkstation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber(modid = MobWorkMMCE.MODID)
public final class ModContent {
    public static final BlockWorkstation WORKSTATION = new BlockWorkstation();
    public static final ComponentType WORKSTATION_COMPONENT = new ComponentType() {
        @Override public String requiresModid() { return null; }
    };
    public static final RequirementTypeMobWorker MOB_WORKER = new RequirementTypeMobWorker();

    static {
        WORKSTATION.setRegistryName(MobWorkMMCE.MODID, "workstation").setTranslationKey(MobWorkMMCE.MODID + ".workstation");
        WORKSTATION_COMPONENT.setRegistryName(MobWorkMMCE.MODID, "workstation");
        MOB_WORKER.setRegistryName(MobWorkMMCE.MODID, "mob_worker");
    }

    private ModContent() {}

    public static void registerTileEntities() {
        GameRegistry.registerTileEntity(TileWorkstation.class, new ResourceLocation(MobWorkMMCE.MODID, "workstation"));
    }

    @SubscribeEvent public static void blocks(RegistryEvent.Register<Block> e) { e.getRegistry().register(WORKSTATION); }
    @SubscribeEvent public static void items(RegistryEvent.Register<Item> e) {
        e.getRegistry().register(new ItemBlock(WORKSTATION).setRegistryName(WORKSTATION.getRegistryName()));
    }
    @SubscribeEvent public static void componentTypes(RegistryEvent.Register<ComponentType> e) {
        e.getRegistry().register(WORKSTATION_COMPONENT);
    }
    @SuppressWarnings({"rawtypes", "unchecked"})
    @SubscribeEvent public static void requirementTypes(RegistryEvent.Register e) {
        if (e.getGenericType() == RequirementType.class) e.getRegistry().register(MOB_WORKER);
    }
}
