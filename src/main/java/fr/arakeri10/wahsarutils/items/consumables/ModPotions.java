package fr.arakeri10.wahsarutils.items.consumables;

import fr.arakeri10.wahsarutils.WahsarUtils;
import fr.arakeri10.wahsarutils.item.WahsarPotion;
import fr.arakeri10.wahsarutils.items.groups.ModItemGroup;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModPotions {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WahsarUtils.MODID);


    public static final RegistryObject<Item> MAGENTA_MINOR_POTION = ITEMS.register("magenta_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 5.0f, 20));


    public static void register(IEventBus eventBus){

        ITEMS.register("blue_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 10.0f, 20));
        ITEMS.register("cyan_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 15.0f, 20));
        ITEMS.register("green_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 20.0f, 20));
        ITEMS.register("orange_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 25.0f, 20));
        ITEMS.register("red_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 30.0f, 20));
        ITEMS.register("white_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 35.0f, 20));
        ITEMS.register("black_minor_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 40.0f, 20));

        ITEMS.register("magenta_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 8.0f, 20));
        ITEMS.register("blue_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 13.0f, 20));
        ITEMS.register("cyan_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 18.0f, 20));
        ITEMS.register("green_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 23.0f, 20));
        ITEMS.register("orange_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 28.0f, 20));
        ITEMS.register("red_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 33.0f, 20));
        ITEMS.register("white_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 38.0f, 20));
        ITEMS.register("black_major_potion", () -> new WahsarPotion(new Item.Properties().group(ModItemGroup.WAHSAR_POTION_GROUP), 43.0f, 20));

        ITEMS.register(eventBus);

    }

}
