package net.Gustavo.gustavomod.client;

import net.Gustavo.gustavomod.Gustavomod;
import net.Gustavo.gustavomod.init.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Gustavomod.MODID, value = Side.CLIENT)
public class ClientEventHandler
{
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event)
    {
        ModelLoader.setCustomModelResourceLocation(
                ModItems.RUBI,
                0,
                new ModelResourceLocation(
                        ModItems.RUBI.getRegistryName(),
                        "inventory"
                )
        );
    }
}