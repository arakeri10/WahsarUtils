package fr.arakeri10.saoutils;

import fr.arakeri10.saoutils.Registry.Registry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


@Mod(SAOUtils.MODID)
public class SAOUtils
{
    public static final String MODID = "saoutils";

    // private static final Logger LOGGER = LogManager.getLogger();

    public SAOUtils() {


        IEventBus EventBus = FMLJavaModLoadingContext.get().getModEventBus();

        Registry.Register(EventBus);

        MinecraftForge.EVENT_BUS.register(this);



        /*
        EventBus.addListener(this::setup);
        EventBus.addListener(this::enqueueIMC);
        EventBus.addListener(this::processIMC);
        */

    }


    /*

    private void setup(final FMLCommonSetupEvent event)
    {

    }


    private void doClientStuff()
    {

    }


    private void enqueueIMC(final InterModEnqueueEvent event)
    {

    }


    private void processIMC(final InterModProcessEvent event)
    {

    }

    @SubscribeEvent
    public void onServerStarting(FMLServerStartingEvent event)
    {

    }

    @Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents {
        @SubscribeEvent
        public static void onBlocksRegistry(final RegistryEvent.Register<Block> blockRegistryEvent) {

        }
    }
    */
}
