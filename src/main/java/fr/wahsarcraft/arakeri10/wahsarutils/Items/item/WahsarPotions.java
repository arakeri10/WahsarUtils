package fr.wahsarcraft.arakeri10.wahsarutils.Items.item;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.items.WahsarPotion;
import fr.wahsarcraft.arakeri10.wahsarutils.WahsarUtils;
import fr.wahsarcraft.arakeri10.wahsarutils.tab.WahsarTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class WahsarPotions {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WahsarUtils.MODID);


    public static final RegistryObject<Item> MAGENTA_MINOR_POTION = ITEMS.register("magenta_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 5.0f));


    public static void register(IEventBus eventBus) {

        ITEMS.register("blue_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 10.0f));
        ITEMS.register("cyan_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 15.0f));
        ITEMS.register("green_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 20.0f));
        ITEMS.register("orange_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 25.0f));
        ITEMS.register("red_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 30.0f));
        ITEMS.register("white_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 35.0f));
        ITEMS.register("black_minor_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 40.0f));

        ITEMS.register("magenta_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 8.0f));
        ITEMS.register("blue_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 13.0f));
        ITEMS.register("cyan_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 18.0f));
        ITEMS.register("green_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 23.0f));
        ITEMS.register("orange_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 28.0f));
        ITEMS.register("red_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 33.0f));
        ITEMS.register("white_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 38.0f));
        ITEMS.register("black_major_potion", () -> new WahsarPotion(new Item.Properties().tab(WahsarTab.WAHSAR_POTIONS_TAB), 43.0f));

        ITEMS.register(eventBus);

    }
}
