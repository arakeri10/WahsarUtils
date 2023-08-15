package fr.wahsarcraft.arakeri10.wahsarutils;

import com.mojang.logging.LogUtils;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarArmor;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarPotions;
import fr.wahsarcraft.arakeri10.wahsarutils.blocks.WahsarBlock;
import fr.wahsarcraft.arakeri10.wahsarutils.blocks.WahsarFlower;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

import java.util.Arrays;

@Mod(WahsarUtils.MODID)
public class WahsarUtils {
    public static final String MODID = "wahsarutils";
    private static final Logger LOGGER = LogUtils.getLogger();

    public WahsarUtils() {

        Register(FMLJavaModLoadingContext.get().getModEventBus());

        MinecraftForge.EVENT_BUS.register(this);
    }

    public void Register(IEventBus eventBus) {

        WahsarItem.register(eventBus);
        WahsarArmor.register(eventBus);
        WahsarPotions.register(eventBus);

        WahsarBlock.register(eventBus);

        eventBus.addListener(this::registry);
        WahsarFlower.register(eventBus);

    }

    public void registry(final FMLClientSetupEvent event) {

        for (RegistryObject<FlowerBlock> flowerBlockRegistryObject : Arrays.asList(WahsarFlower.BLACK_MYSTICAL_FLOWER, WahsarFlower.BLUE_MYSTICAL_FLOWER, WahsarFlower.BROWN_MYSTICAL_FLOWER, WahsarFlower.CYAN_MYSTICAL_FLOWER, WahsarFlower.GRAY_MYSTICAL_FLOWER, WahsarFlower.GREEN_MYSTICAL_FLOWER, WahsarFlower.LIGHT_BLUE_MYSTICAL_FLOWER, WahsarFlower.LIGHT_GRAY_MYSTICAL_FLOWER, WahsarFlower.LIME_MYSTICAL_FLOWER, WahsarFlower.MAGENTA_MYSTICAL_FLOWER, WahsarFlower.ORANGE_MYSTICAL_FLOWER, WahsarFlower.PINK_MYSTICAL_FLOWER, WahsarFlower.PURPLE_MYSTICAL_FLOWER, WahsarFlower.RED_MYSTICAL_FLOWER, WahsarFlower.WHITE_MYSTICAL_FLOWER, WahsarFlower.YELLOW_MYSTICAL_FLOWER, WahsarFlower.BLACK_MUSHROOM, WahsarFlower.BLUE_MUSHROOM, WahsarFlower.BROWN_MUSHROOM, WahsarFlower.CYAN_MUSHROOM, WahsarFlower.GRAY_MUSHROOM, WahsarFlower.GREEN_MUSHROOM, WahsarFlower.LIGHT_GRAY_MUSHROOM, WahsarFlower.LIGHT_BLUE_MUSHROOM, WahsarFlower.LIME_MUSHROOM, WahsarFlower.MAGENTA_MUSHROOM, WahsarFlower.ORANGE_MUSHROOM, WahsarFlower.PINK_MUSHROOM, WahsarFlower.PURPLE_MUSHROOM, WahsarFlower.RED_MUSHROOM, WahsarFlower.WHITE_MUSHROOM, WahsarFlower.YELLOW_MUSHROOM)) {
            ItemBlockRenderTypes.setRenderLayer(flowerBlockRegistryObject.get(), RenderType.cutout());
        }
    }


}
