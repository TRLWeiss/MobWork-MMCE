package io.github.mobworkmmce;

import io.github.mobworkmmce.registry.ModContent;
import io.github.mobworkmmce.work.WorkManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.MissingModsException;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionParser;

@Mod(modid = MobWorkMMCE.MODID, name = MobWorkMMCE.NAME, version = MobWorkMMCE.VERSION,
    dependencies = "required-after:modularmachinery@[2.3.2,);after:mixinbooter;after:jei@[4.16.1.1013,)")
public final class MobWorkMMCE {
    public static final String MODID = "mobworkmmce";
    public static final String NAME = "Mob Work for MMCE";
    public static final String VERSION = "1.0.1";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // MMCE's blueprint GUI directly uses JEI renderer classes. Keep JEI optional
        // on dedicated servers, but fail with Forge's readable missing-mods screen on clients.
        if (event.getSide().isClient() && !Loader.isModLoaded("jei")) {
            MissingModsException missing = new MissingModsException(MODID, NAME);
            missing.addMissingMod(
                new DefaultArtifactVersion("jei", VersionParser.parseRange("[4.16.1.1013,)")),
                null,
                true
            );
            throw missing;
        }
        ModContent.registerTileEntities();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(WorkManager.INSTANCE);
    }
}
