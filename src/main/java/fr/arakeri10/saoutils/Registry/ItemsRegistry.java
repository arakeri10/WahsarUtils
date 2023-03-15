package fr.arakeri10.saoutils.Registry;

import fr.arakeri10.saoutils.blocks.ModBlocks;
import fr.arakeri10.saoutils.blocks.ModFlower;
import fr.arakeri10.saoutils.items.ModArmors;
import fr.arakeri10.saoutils.items.ModItems;
import fr.arakeri10.saoutils.items.ModPotions;
import net.minecraftforge.eventbus.api.IEventBus;

public class ItemsRegistry {

    public static void Register(IEventBus EventBus){

        ModItems.register(EventBus);
        ModArmors.register(EventBus);
        ModPotions.register(EventBus);
        ModBlocks.register(EventBus);
        ModFlower.register(EventBus);

    }
}
