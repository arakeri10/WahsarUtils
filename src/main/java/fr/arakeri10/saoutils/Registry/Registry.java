package fr.arakeri10.saoutils.Registry;

import fr.arakeri10.saoutils.blocks.ModBlocks;
import fr.arakeri10.saoutils.blocks.ModFlower;
import fr.arakeri10.saoutils.items.armors.ModArmors;
import fr.arakeri10.saoutils.items.items.ModItems;
import fr.arakeri10.saoutils.items.consumables.ModPotions;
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
