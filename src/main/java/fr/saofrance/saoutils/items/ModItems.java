package fr.saofrance.saoutils.items;

import fr.saofrance.saoutils.Main;
import fr.saofrance.saoutils.item.SAOPotion;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;


public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Main.MODID);

    //logo
    public static final RegistryObject<Item> SAO_LOGO = ITEMS.register("logo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTINE_INGOT = ITEMS.register("adamantine_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_SWORD = ITEMS.register("adamantine_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_CHESTPLATE = ITEMS.register("adamantine_chestplate", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    //Tools
        //Pickaxe
    public static final RegistryObject<Item> VYROXERES_PICKAXE = ITEMS.register("vyroxeres_pickaxe", () -> new PickaxeItem(ModItemTier.EQUILIBRAGE, 0, -3f, new Item.Properties().group(ModItemGroup.SAO_TOOL_GROUP)));
        //Axe
    public static final RegistryObject<Item> AXE_Three = ITEMS.register("axe_three", () -> new AxeItem(ModItemTier.EQUILIBRAGE, 0, -3f, new Item.Properties().group(ModItemGroup.SAO_TOOL_GROUP)));
        //Shovel

        //Hoe

    //Armor

    public static final RegistryObject<Item> VYROXERES_BOOTS = ITEMS.register("vyroxeres_boots", () -> new ArmorItem(ModArmorMaterial.VYROXERES, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VYROXERES_LEGGINGS = ITEMS.register("vyroxeres_leggings", () -> new ArmorItem(ModArmorMaterial.VYROXERES, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VYROXERES_CHESTPLATE = ITEMS.register("vyroxeres_chestplate", () -> new ArmorItem(ModArmorMaterial.VYROXERES, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VYROXERES_HELMET = ITEMS.register("vyroxeres_helmet", () -> new ArmorItem(ModArmorMaterial.VYROXERES, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> BRONZE_BOOTS = ITEMS.register("bronze_boots", () -> new ArmorItem(ModArmorMaterial.BRONZE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRONZE_LEGGINGS = ITEMS.register("bronze_leggings", () -> new ArmorItem(ModArmorMaterial.BRONZE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRONZE_CHESTPLATE = ITEMS.register("bronze_chestplate", () -> new ArmorItem(ModArmorMaterial.BRONZE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRONZE_HELMET = ITEMS.register("bronze_helmet", () -> new ArmorItem(ModArmorMaterial.BRONZE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> STEELEAF_BOOTS = ITEMS.register("steeleaf_boots", () -> new ArmorItem(ModArmorMaterial.STEELEAF, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEELEAF_LEGGINGS = ITEMS.register("steeleaf_leggings", () -> new ArmorItem(ModArmorMaterial.STEELEAF, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEELEAF_CHESTPLATE = ITEMS.register("steeleaf_chestplate", () -> new ArmorItem(ModArmorMaterial.STEELEAF, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEELEAF_HELMET = ITEMS.register("steeleaf_helmet", () -> new ArmorItem(ModArmorMaterial.STEELEAF, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> DAMASCUS_STEEL_BOOTS = ITEMS.register("damascus_steel_boots", () -> new ArmorItem(ModArmorMaterial.DAMASCUS_STEEL, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_LEGGINGS = ITEMS.register("damascus_steel_leggings", () -> new ArmorItem(ModArmorMaterial.DAMASCUS_STEEL, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_CHESTPLATE = ITEMS.register("damascus_steel_chestplate", () -> new ArmorItem(ModArmorMaterial.DAMASCUS_STEEL, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_HELMET = ITEMS.register("damascus_steel_helmet", () -> new ArmorItem(ModArmorMaterial.DAMASCUS_STEEL, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> SILVER_BOOTS = ITEMS.register("silver_boots", () -> new ArmorItem(ModArmorMaterial.SILVER, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SILVER_LEGGINGS = ITEMS.register("silver_leggings", () -> new ArmorItem(ModArmorMaterial.SILVER, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SILVER_CHESTPLATE = ITEMS.register("silver_chestplate", () -> new ArmorItem(ModArmorMaterial.SILVER, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SILVER_HELMET = ITEMS.register("silver_helmet", () -> new ArmorItem(ModArmorMaterial.SILVER, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> MITHRIL_BOOTS = ITEMS.register("mithril_boots", () -> new ArmorItem(ModArmorMaterial.MITHRIL, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> MITHRIL_LEGGINGS = ITEMS.register("mithril_leggings", () -> new ArmorItem(ModArmorMaterial.MITHRIL, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> MITHRIL_CHESTPLATE = ITEMS.register("mithril_chestplate", () -> new ArmorItem(ModArmorMaterial.MITHRIL, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> MITHRIL_HELMET = ITEMS.register("mithril_helmet", () -> new ArmorItem(ModArmorMaterial.MITHRIL, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> ORICHALCUM_BOOTS = ITEMS.register("orichalcum_boots", () -> new ArmorItem(ModArmorMaterial.ORICHALCUM, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_LEGGINGS = ITEMS.register("orichalcum_leggings", () -> new ArmorItem(ModArmorMaterial.ORICHALCUM, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_CHESTPLATE = ITEMS.register("orichalcum_chestplate", () -> new ArmorItem(ModArmorMaterial.ORICHALCUM, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_HELMET = ITEMS.register("orichalcum_helmet", () -> new ArmorItem(ModArmorMaterial.ORICHALCUM, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> CERUCLASE_BOOTS = ITEMS.register("ceruclase_boots", () -> new ArmorItem(ModArmorMaterial.CERUCLASE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_LEGGINGS = ITEMS.register("ceruclase_leggings", () -> new ArmorItem(ModArmorMaterial.CERUCLASE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_CHESTPLATE = ITEMS.register("ceruclase_chestplate", () -> new ArmorItem(ModArmorMaterial.CERUCLASE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_HELMET = ITEMS.register("ceruclase_helmet", () -> new ArmorItem(ModArmorMaterial.CERUCLASE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> VULCANITE_BOOTS = ITEMS.register("vulcanite_boots", () -> new ArmorItem(ModArmorMaterial.VULCANITE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VULCANITE_LEGGINGS = ITEMS.register("vulcanite_leggings", () -> new ArmorItem(ModArmorMaterial.VULCANITE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VULCANITE_CHESTPLATE = ITEMS.register("vulcanite_chestplate", () -> new ArmorItem(ModArmorMaterial.VULCANITE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> VULCANITE_HELMET = ITEMS.register("vulcanite_helmet", () -> new ArmorItem(ModArmorMaterial.VULCANITE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> STEEL_BOOTS = ITEMS.register("steel_boots", () -> new ArmorItem(ModArmorMaterial.STEEL, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEEL_LEGGINGS = ITEMS.register("steel_leggings", () -> new ArmorItem(ModArmorMaterial.STEEL, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEEL_CHESTPLATE = ITEMS.register("steel_chestplate", () -> new ArmorItem(ModArmorMaterial.STEEL, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> STEEL_HELMET = ITEMS.register("steel_helmet", () -> new ArmorItem(ModArmorMaterial.STEEL, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> CELENEGIL_BOOTS = ITEMS.register("celenegil_boots", () -> new ArmorItem(ModArmorMaterial.CELENEGIL, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_LEGGINGS = ITEMS.register("celenegil_leggings", () -> new ArmorItem(ModArmorMaterial.CELENEGIL, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_CHESTPLATE = ITEMS.register("celenegil_chestplate", () -> new ArmorItem(ModArmorMaterial.CELENEGIL, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_HELMET = ITEMS.register("celenegil_helmet", () -> new ArmorItem(ModArmorMaterial.CELENEGIL, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> ARCTICARMOR_BOOTS = ITEMS.register("arcticarmor_boots", () -> new ArmorItem(ModArmorMaterial.ARCTICARMOR, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ARCTICARMOR_LEGGINGS = ITEMS.register("arcticarmor_leggings", () -> new ArmorItem(ModArmorMaterial.ARCTICARMOR, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ARCTICARMOR_CHESTPLATE = ITEMS.register("arcticarmor_chestplate", () -> new ArmorItem(ModArmorMaterial.ARCTICARMOR, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ARCTICARMOR_HELMET = ITEMS.register("arcticarmor_helmet", () -> new ArmorItem(ModArmorMaterial.ARCTICARMOR, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> PLATINUM_BOOTS = ITEMS.register("platinum_boots", () -> new ArmorItem(ModArmorMaterial.PLATINUM, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> PLATINUM_LEGGINGS = ITEMS.register("platinum_leggings", () -> new ArmorItem(ModArmorMaterial.PLATINUM, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> PLATINUM_CHESTPLATE = ITEMS.register("platinum_chestplate", () -> new ArmorItem(ModArmorMaterial.PLATINUM, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> PLATINUM_HELMET = ITEMS.register("platinum_helmet", () -> new ArmorItem(ModArmorMaterial.PLATINUM, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> BRASS_BOOTS = ITEMS.register("brass_boots", () -> new ArmorItem(ModArmorMaterial.BRASS, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRASS_LEGGINGS = ITEMS.register("brass_leggings", () -> new ArmorItem(ModArmorMaterial.BRASS, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRASS_CHESTPLATE = ITEMS.register("brass_chestplate", () -> new ArmorItem(ModArmorMaterial.BRASS, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> BRASS_HELMET = ITEMS.register("brass_helmet", () -> new ArmorItem(ModArmorMaterial.BRASS, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> NAGA_SCALE_BOOTS = ITEMS.register("naga_scale_boots", () -> new ArmorItem(ModArmorMaterial.EMERALD, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> NAGA_SCALE_LEGGINGS = ITEMS.register("naga_scale_leggings", () -> new ArmorItem(ModArmorMaterial.NAGA, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> NAGA_SCALE_CHESTPLATE = ITEMS.register("naga_scale_chestplate", () -> new ArmorItem(ModArmorMaterial.NAGA, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> TARTARITE_BOOTS = ITEMS.register("tartarite_boots", () -> new ArmorItem(ModArmorMaterial.TARTARITE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> TARTARITE_LEGGINGS = ITEMS.register("tartarite_leggings", () -> new ArmorItem(ModArmorMaterial.TARTARITE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> TARTARITE_CHESTPLATE = ITEMS.register("tartarite_chestplate", () -> new ArmorItem(ModArmorMaterial.TARTARITE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> TARTARITE_HELMET = ITEMS.register("tartarite_helmet", () -> new ArmorItem(ModArmorMaterial.TARTARITE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> ADAMANTINE_BOOTS = ITEMS.register("adamantine_boots", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_LEGGINGS = ITEMS.register("adamantine_leggings", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_HELMET = ITEMS.register("adamantine_helmet", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> SHADOW_IRON_BOOTS = ITEMS.register("shadow_iron_boots", () -> new ArmorItem(ModArmorMaterial.SHADOW_IRON, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_LEGGINGS = ITEMS.register("shadow_iron_leggings", () -> new ArmorItem(ModArmorMaterial.SHADOW_IRON, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_CHESTPLATE = ITEMS.register("shadow_iron_chestplate", () -> new ArmorItem(ModArmorMaterial.SHADOW_IRON, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_HELMET = ITEMS.register("shadow_iron_helmet", () -> new ArmorItem(ModArmorMaterial.SHADOW_IRON, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> AMORDRINE_BOOTS = ITEMS.register("amordrine_boots", () -> new ArmorItem(ModArmorMaterial.AMORDRINE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_LEGGINGS = ITEMS.register("amordrine_leggings", () -> new ArmorItem(ModArmorMaterial.AMORDRINE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_CHESTPLATE = ITEMS.register("amordrine_chestplate", () -> new ArmorItem(ModArmorMaterial.AMORDRINE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_HELMET = ITEMS.register("amordrine_helmet", () -> new ArmorItem(ModArmorMaterial.AMORDRINE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> DESICHALKOS_BOOTS = ITEMS.register("desichalkos_boots", () -> new ArmorItem(ModArmorMaterial.DESICHALKOS, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_LEGGINGS = ITEMS.register("desichalkos_leggings", () -> new ArmorItem(ModArmorMaterial.DESICHALKOS, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_CHESTPLATE = ITEMS.register("desichalkos_chestplate", () -> new ArmorItem(ModArmorMaterial.DESICHALKOS, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_HELMET = ITEMS.register("desichalkos_helmet", () -> new ArmorItem(ModArmorMaterial.DESICHALKOS, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> ELECTRUM_BOOTS = ITEMS.register("electrum_boots", () -> new ArmorItem(ModArmorMaterial.ELECTRUM, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_LEGGINGS = ITEMS.register("electrum_leggings", () -> new ArmorItem(ModArmorMaterial.ELECTRUM, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_CHESTPLATE = ITEMS.register("electrum_chestplate", () -> new ArmorItem(ModArmorMaterial.ELECTRUM, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_HELMET = ITEMS.register("electrum_helmet", () -> new ArmorItem(ModArmorMaterial.ELECTRUM, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> INOLASHITE_BOOTS = ITEMS.register("inolashite_boots", () -> new ArmorItem(ModArmorMaterial.INOLASHITE, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_LEGGINGS = ITEMS.register("inolashite_leggings", () -> new ArmorItem(ModArmorMaterial.INOLASHITE, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_CHESTPLATE = ITEMS.register("inolashite_chestplate", () -> new ArmorItem(ModArmorMaterial.INOLASHITE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_HELMET = ITEMS.register("inolashite_helmet", () -> new ArmorItem(ModArmorMaterial.INOLASHITE, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    public static final RegistryObject<Item> COPPER_BOOTS = ITEMS.register("copper_boots", () -> new ArmorItem(ModArmorMaterial.COPPER, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> COPPER_LEGGINGS = ITEMS.register("copper_leggings", () -> new ArmorItem(ModArmorMaterial.COPPER, EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> COPPER_CHESTPLATE = ITEMS.register("copper_chestplate", () -> new ArmorItem(ModArmorMaterial.COPPER, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
    public static final RegistryObject<Item> COPPER_HELMET = ITEMS.register("copper_helmet", () -> new ArmorItem(ModArmorMaterial.COPPER, EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));

    //Food
    public static final RegistryObject<Item> MEAT = ITEMS.register("meat", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_FOOD_GROUP).food(new Food.Builder().saturation(1.5f).hunger(4).build())));


    //Potions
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

    public static final RegistryObject<Item> IVOIR_SWORD_BB = ITEMS.register("epee_en_ivoire_exotique", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));

    public static void register(IEventBus eventBus){
        String[] items = new String[]{
                "adamantine_dust", "quicksilver_dust", "rubracium_dust", "shadow_steel_dust", "silver_dust", "steel_dust", "sanguinite_dust", "shadow_iron_dust", "tartarite_dust", "thermite_dust", "tin_dust", "vulcanite_dust", "vyroxeres_dust", "zinc_dust", "lutetium_dust", "manganese_dust", "meutoite_dust", "midasium_dust", "mithril_dust", "orichalcum_dust", "osmium_dust", "oureclase_dust", "pixie_dust", "platinum_dust", "prometheum_dust", "damascus_steel_dust", "deep_iron_dust", "desichalkos_dust", "electrum_dust", "etherium_dust", "eximite_dust", "gold_dust", "haderoth_dust", "hepatizon_dust", "ignatius_dust", "infuscolium_dust", "inolashite_dust", "iron_dust", "kalendrite_dust", "krik_dust", "lemurite_dust", "alduorite_dust", "amordrine_dust", "angmallen_dust", "astral_silver_dust", "atlarus_dust", "black_steel_dust", "brass_dust", "bronze_dust", "carmot_dust", "celenegil_dust", "ceruclase_dust", "copper_dust", "dusteal", "dusted", "dustellow", "dustime", "dustink", "dustinky", "dustlack", "dustlue", "dustold", "dustreen", "dustrimson", "dusturple", "quicksilver_ingot", "rubracium_ingot", "sanguinite_ingot", "shadow_iron_ingot", "shadow_steel_ingot", "silver_ingot", "steel_ingot", "tartarite_ingot", "tin_ingot", "vulcanite_ingot", "vyroxeres_ingot", "zinc_ingot", "lutetium_ingot", "manganese_ingot", "meutoite_ingot", "midasium_ingot", "mithril_ingot", "orichalcum_ingot", "osmium_ingot", "oureclase_ingot", "platinum_ingot", "prometheum_ingot", "damascus_steel_ingot", "deep_iron_ingot", "desichalkos_ingot", "electrum_ingot", "etherium_ingot", "eximite_ingot", "haderoth_ingot", "hepatizon_ingot", "ignatius_ingot", "infuscolium_ingot", "inolashite_ingot", "kalendrite_ingot", "krik_ingot", "lemurite_ingot", "alduorite_ingot", "amordrine_ingot", "angmallen_ingot", "astral_silver_ingot", "atlarus_ingot", "black_steel_ingot", "brass_ingot", "bronze_ingot", "carmot_ingot", "celenegil_ingot", "ceruclase_ingot", "copper_ingot", "malachite", "adamantine_nugget", "quicksilver_nugget", "rubracium_nugget", "sanguinite_nugget", "shadow_iron_nugget", "shadow_steel_nugget", "silver_nugget", "steel_nugget", "tartarite_nugget", "tin_nugget", "vulcanite_nugget", "vyroxeres_nugget", "zinc_nugget", "lutetium_nugget", "manganese_nugget", "meutoite_nugget", "midasium_nugget", "mithril_nugget", "orichalcum_nugget", "osmium_nugget", "oureclase_nugget", "platinum_nugget", "prometheum_nugget", "damascus_steel_nugget", "deep_iron_nugget", "desichalkos_nugget", "electrum_nugget", "etherium_nugget", "eximite_nugget", "haderoth_nugget", "hepatizon_nugget", "ignatius_nugget", "infuscolium_nugget", "inolashite_nugget", "kalendrite_nugget", "krik_nugget", "lemurite_nugget", "alduorite_nugget", "amordrine_nugget", "angmallen_nugget", "astral_silver_nugget", "atlarus_nugget", "black_steel_nugget", "brass_nugget", "bronze_nugget", "carmot_nugget", "celenegil_nugget", "ceruclase_nugget", "copper_nugget", "greendye", "stonengot", "crystalbleu", "crystalnoir", "crystalorange", "crystalrouge", "crystalviolet", "sharded", "shardhite", "shardlue", "shardmber", "shardreen", "shardurple", "essence_aloeswood", "essence_apple", "essence_clam", "essence_frankincense", "essence_ice", "essence_lavender", "essence_mint", "essence_rose", "essence_sandalwood", "essence_vanilla", "essence_yuzu", "fragment_noir", "fragment_jaune", "fragment_orange", "fragment_cyan", "fragment_vert", "fragment_bleu", "fragment_magenta", "fragment_violet", "fragment_rose", "fragment_rouge", "naga_scale", "npc_sac", "npc_key_one", "npc_key_two", "npc_fire", "npc_skull", "npc_scroll", "npc_collar", "npc_mask", "alpha_fur", "amber", "amethyst", "oak_log", "acacia_log", "spruce_log", "birch_log", "kohls", "kilo_kohls", "mega_kohls", "giga_kohls", "tera_kohls", "peta_kohls", "small_spider", "gaia_ingot", "grass_horn", "leaves_horn", "snow_horn", "mint_leaf", "raw_leaf", "bandit_bag", "diamond_coin", "emerald_coin", "gold_coin", "wood_coin", "iron_coin", "bronze_coin", "stone_coin", "acacia_plank", "birch_plank", "oak_plank", "spruce_plank", "sapphire", "yellow_scroll", "white_scroll", "black_scroll", "blue_scroll", "green_hell", "red_hell", "blue_hell", "armor_stone", "sword_stone", "ectoplasm", "phoenix_feather", "cerf_horn", "armor_shard", "black_bear_cape", "brown_bear_cape", "white_bear_cape", "bear_skin_black", "bear_skin_brown", "bear_skin_white", "red_deathworm", "white_deathworm", "yellow_deathworm", "blood_bottle", "tears_bottle", "fire_dragon_blood", "hydra_fang", "hydra_venom", "ice_dragon_blood", "ironwood_raw", "magic_beans", "manuscript", "orange_larva", "green_larva", "pixie_wings", "scales_amythest", "scales_black", "scales_blue", "scales_bronze", "scales_copper", "scales_electric", "scales_gray", "scales_green", "scales_red", "scales_sapphire", "scales_silver", "scales_white", "sea_scales_blue", "sea_scales_bronze", "sea_scales_deepblue", "sea_scales_green", "sea_scales_purple", "sea_scales_red", "sea_scales_teal", "sea_serpent_tooth", "shiny_scales", "tower_relic", "transformation_powder", "troll_horn", "turkey_egg", "wolf_cape_arctic", "wolf_cape_black", "wolf_cape_brown", "wolf_cape_classic", "wolf_cape_red", "wolf_cape_timber", "wolf_pelt_arctic", "wolf_pelt_black", "wolf_pelt_brown", "wolf_pelt_red", "wolf_pelt_snowy", "wolf_pelt_timber", "ancient_coin", "element_air", "element_earth", "element_fire", "element_water", "big_gem_sapphire", "hammer", "heart", "money", "skull", "sledge_hammer", "spell_holy", "spell_ice", "spell_lightning", "spell_nature", "spell_arcane", "spell_dark", "spell_fire", "ancient_scroll", "artifact", "bag", "green_branche", "green_sheet", "green_fruit", "brown_leather", "red_leather", "gray_leather", "pink_leather", "orange_leather", "gland", "jerky_beef", "jerky_chicken", "jerky_monster", "jerky_mutton", "jerky_pork", "jerky_pufferfish", "jerky_rabbit", "angler_tooth", "silt_crab_claw"
        };

        for (String item: items) {
            RegistryObject<Item> ITEM = ITEMS.register(item, () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
        }

        String[] swords = new String[]{
            "vyroxeres_sword", "copper_sword", "ivory_sword", "stealeaf_sword", "bandit_glaive", "bandit_axe", "annealblade", "ceruclase_sword", "draconic_spear", "draconic_hammer", "mithril_sword", "prometheum_sword", "quicksilver_sword", "krik_sword", "oureclase_sword", "silver_sword", "steel_sword", "infected_sword", "nebuleuse_spear", "taurus_hammer", "bronze_spear", "bear_claw", "frost_warhammer", "bronze_glaive", "tartarite_sword", "vulcanite_sword", "treant_sword", "shadow_iron_sword", "amordrine_sword", "desichalkos_sword", "electrum_sword", "inolashite_sword",

        };
        for (String sword: swords) {
            RegistryObject<Item> SWORD = ITEMS.register(sword, () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
        }

        ITEMS.register(eventBus);
    }
}
