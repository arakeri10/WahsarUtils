package fr.arakeri10.saoutils.items.consumables;

import fr.arakeri10.saoutils.SAOUtils;
import fr.arakeri10.saoutils.item.SAOPotion;
import fr.arakeri10.saoutils.items.groups.ModItemGroup;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModPotions {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SAOUtils.MODID);


    public static final RegistryObject<Item> MAGENTA_MINOR_POTION = ITEMS.register("magenta_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 5.0f));


    public static void register(IEventBus eventBus){

        ITEMS.register("blue_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 10.0f));
        ITEMS.register("cyan_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 15.0f));
        ITEMS.register("green_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 20.0f));
        ITEMS.register("orange_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 25.0f));
        ITEMS.register("red_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 30.0f));
        ITEMS.register("white_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 35.0f));
        ITEMS.register("black_minor_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 40.0f));

        ITEMS.register("magenta_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 8.0f));
        ITEMS.register("blue_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 13.0f));
        ITEMS.register("cyan_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 18.0f));
        ITEMS.register("green_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 23.0f));
        ITEMS.register("orange_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 28.0f));
        ITEMS.register("red_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 33.0f));
        ITEMS.register("white_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 38.0f));
        ITEMS.register("black_major_potion", () -> new SAOPotion(new Item.Properties().group(ModItemGroup.SAO_POTION_GROUP), 43.0f));

        ITEMS.register(eventBus);

    }

}
