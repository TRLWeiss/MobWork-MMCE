package io.github.mobworkmmce.client;

import io.github.mobworkmmce.MobWorkMMCE;
import io.github.mobworkmmce.registry.ModContent;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

/** Client-only model bindings for blocks registered by this addon. */
@Mod.EventBusSubscriber(modid = MobWorkMMCE.MODID, value = Side.CLIENT)
public final class ClientModelRegistration {
    private ClientModelRegistration() {}

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        Item workstation = Item.getItemFromBlock(ModContent.WORKSTATION);
        ModelLoader.setCustomModelResourceLocation(
            workstation,
            0,
            new ModelResourceLocation(ModContent.WORKSTATION.getRegistryName(), "inventory")
        );
    }
}
