package io.github.mobworkmmce;

import io.github.mobworkmmce.registry.ModContent;
import io.github.mobworkmmce.work.WorkManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = MobWorkMMCE.MODID, name = MobWorkMMCE.NAME, version = MobWorkMMCE.VERSION,
    dependencies = "required-after:modularmachinery@[2.3.2,);after:mixinbooter")
public final class MobWorkMMCE {
    public static final String MODID = "mobworkmmce";
    public static final String NAME = "Mob Work for MMCE";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModContent.registerTileEntities();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(WorkManager.INSTANCE);
    }
}
