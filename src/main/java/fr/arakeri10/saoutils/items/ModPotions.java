package fr.arakeri10.saoutils.items;

import fr.arakeri10.saoutils.SAOUtils;
import fr.arakeri10.saoutils.item.SAOPotion;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModPotions {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SAOUtils.MODID);


    public static final RegistryObject<Item> MAGENTA_MINOR_POTION = ITEMS.register("magenta_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 5.0f));
    public static final RegistryObject<Item> BLUE_MINOR_POTION = ITEMS.register("blue_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 10.0f));
    public static final RegistryObject<Item> CYAN_MINOR_POTION = ITEMS.register("cyan_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 15.0f));
    public static final RegistryObject<Item> GREEN_MINOR_POTION = ITEMS.register("green_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 20.0f));
    public static final RegistryObject<Item> ORANGE_MINOR_POTION = ITEMS.register("orange_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 25.0f));
    public static final RegistryObject<Item> RED_MINOR_POTION = ITEMS.register("red_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 30.0f));
    public static final RegistryObject<Item> WHITE_MINOR_POTION = ITEMS.register("white_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 35.0f));
    public static final RegistryObject<Item> BLACK_MINOR_POTION = ITEMS.register("black_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 40.0f));

    public static final RegistryObject<Item> MAGENTA_MAJOR_POTION = ITEMS.register("magenta_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 8.0f));
    public static final RegistryObject<Item> BLUE_MAJOR_POTION = ITEMS.register("blue_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 13.0f));
    public static final RegistryObject<Item> CYAN_MAJOR_POTION = ITEMS.register("cyan_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 18.0f));
    public static final RegistryObject<Item> GREEN_MAJOR_POTION = ITEMS.register("green_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 23.0f));
    public static final RegistryObject<Item> ORANGE_MAJOR_POTION = ITEMS.register("orange_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 28.0f));
    public static final RegistryObject<Item> RED_MAJOR_POTION = ITEMS.register("red_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 33.0f));
    public static final RegistryObject<Item> WHITE_MAJOR_POTION = ITEMS.register("white_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 38.0f));
    public static final RegistryObject<Item> BLACK_MAJOR_POTION = ITEMS.register("black_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 43.0f));

    public static void register(IEventBus eventBus){

        ITEMS.register(eventBus);

    }

}
