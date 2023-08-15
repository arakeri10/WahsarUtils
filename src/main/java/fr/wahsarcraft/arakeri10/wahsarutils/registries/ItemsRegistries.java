package fr.wahsarcraft.arakeri10.wahsarutils.registries;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarArmor;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarPotions;
import fr.wahsarcraft.arakeri10.wahsarutils.blocks.WahsarBlock;
import fr.wahsarcraft.arakeri10.wahsarutils.blocks.WahsarFlower;
import net.minecraftforge.eventbus.api.IEventBus;

public class ItemsRegistries {

    public static void Register(IEventBus eventBus) {

        WahsarItem.register(eventBus);
        WahsarArmor.register(eventBus);
        WahsarPotions.register(eventBus);

        WahsarBlock.register(eventBus);

        // eventBus.addListener(WahsarUtils::registry);
        WahsarFlower.register(eventBus);

    }
}
