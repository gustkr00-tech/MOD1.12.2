package net.Gustavo.gustavomod.init;

import net.Gustavo.gustavomod.Gustavomod;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Gustavomod.MODID)
public class ModItems
{
    public static final Item RUBI = new Item()
            .setRegistryName(new ResourceLocation(Gustavomod.MODID, "rubi"))
            .setUnlocalizedName(Gustavomod.MODID + ".rubi")
            .setCreativeTab(CreativeTabs.MATERIALS);

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event)
    {
        event.getRegistry().register(RUBI);
    }
}