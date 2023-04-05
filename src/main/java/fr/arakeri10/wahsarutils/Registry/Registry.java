package fr.arakeri10.wahsarutils.Registry;

import fr.arakeri10.wahsarutils.blocks.ModBlocks;
import fr.arakeri10.wahsarutils.blocks.ModFlower;
import fr.arakeri10.wahsarutils.items.armors.ModArmors;
import fr.arakeri10.wahsarutils.items.items.ModItems;
import fr.arakeri10.wahsarutils.items.consumables.ModPotions;
import net.minecraftforge.eventbus.api.IEventBus;

public class Registry {

    public static void Register(IEventBus EventBus){

        ModItems.register(EventBus);
        ModArmors.register(EventBus);
        ModPotions.register(EventBus);

        ModBlocks.register(EventBus);


        EventBus.addListener(FlowersRegitry::Registry);
        ModFlower.register(EventBus);

    }
}
