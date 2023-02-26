package fr.saofrance.saoutils;

import fr.saofrance.saoutils.blocks.ModBlocks;
import fr.saofrance.saoutils.blocks.ModFlower;
import fr.saofrance.saoutils.items.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.event.lifecycle.InterModProcessEvent;
import net.minecraftforge.fml.event.server.FMLServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.stream.Collectors;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Main.MODID)
public class Main
{
    public static final String MODID = "saoutils";

    // Directly reference a log4j logger.
    private static final Logger LOGGER = LogManager.getLogger();

    public Main() {
        // Register the setup method for modloading
        IEventBus EventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(EventBus);
        ModBlocks.register(EventBus);
        ModFlower.register(EventBus);

        EventBus.addListener(this::setup);
        // Register the enqueueIMC method for modloading
        EventBus.addListener(this::enqueueIMC);
        // Register the processIMC method for modloading
        EventBus.addListener(this::processIMC);
        // Register the doClientStuff method for modloading
        EventBus.addListener(this::doClientStuff);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event)
    {
        // some preinit code
        LOGGER.info("HELLO FROM PREINIT");
        LOGGER.info("DIRT BLOCK >> {}", Blocks.DIRT.getRegistryName());
    }

    private void doClientStuff(final FMLClientSetupEvent event) {
        RenderTypeLookup.setRenderLayer(ModFlower.BLACK_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.BLUE_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.BROWN_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.CYAN_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.GRAY_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.GREEN_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIGHT_BLUE_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIGHT_GRAY_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIME_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.MAGENTA_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.ORANGE_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.PINK_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.PURPLE_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.RED_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.WHITE_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.YELLOW_MYSTICAL_FLOWER.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.BLACK_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.BLUE_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.BROWN_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.CYAN_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.GRAY_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.GREEN_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIGHT_GRAY_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIGHT_BLUE_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.LIME_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.MAGENTA_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.ORANGE_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.PINK_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.PURPLE_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.RED_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.WHITE_MUSHROOM.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(ModFlower.YELLOW_MUSHROOM.get(), RenderType.getCutout());

    }

    private void enqueueIMC(final InterModEnqueueEvent event)
    {
        // some example code to dispatch IMC to another mod
        InterModComms.sendTo("examplemod", "helloworld", () -> { LOGGER.info("Hello world from the MDK"); return "Hello world";});
    }

    private void processIMC(final InterModProcessEvent event)
    {
        // some example code to receive and process InterModComms from other mods
        LOGGER.info("Got IMC {}", event.getIMCStream().
                map(m->m.getMessageSupplier().get()).
                collect(Collectors.toList()));
    }
    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(FMLServerStartingEvent event) {
        // do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically subscribe events on the contained class (this is subscribing to the MOD
    // Event bus for receiving Registry Events)
    @Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents {
        @SubscribeEvent
        public static void onBlocksRegistry(final RegistryEvent.Register<Block> blockRegistryEvent) {
            // register a new block here
            LOGGER.info("HELLO from Register Block");
        }
    }
}
