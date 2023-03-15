package fr.arakeri10.saoutils.items;

import fr.arakeri10.saoutils.SAOUtils;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModArmors {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SAOUtils.MODID);

    public static void register(IEventBus eventBus){

        ModArmorMaterial[] materials = new ModArmorMaterial[]{
                ModArmorMaterial.VYROXERES, ModArmorMaterial.BRONZE, ModArmorMaterial.STEELEAF, ModArmorMaterial.DAMASCUS_STEEL, ModArmorMaterial.SILVER, ModArmorMaterial.MITHRIL, ModArmorMaterial.ORICHALCUM, ModArmorMaterial.CERUCLASE, ModArmorMaterial.VULCANITE, ModArmorMaterial.STEEL, ModArmorMaterial.CELENEGIL, ModArmorMaterial.ARCTICARMOR, ModArmorMaterial.PLATINUM, ModArmorMaterial.BRASS, ModArmorMaterial.NAGA, ModArmorMaterial.TARTARITE, ModArmorMaterial.ADAMANTINE, ModArmorMaterial.SHADOW_IRON, ModArmorMaterial.AMORDRINE, ModArmorMaterial.DESICHALKOS, ModArmorMaterial.ELECTRUM, ModArmorMaterial.INOLASHITE, ModArmorMaterial.COPPER
        };

        String[] armors = new String[]{
                "vyroxeres", "bronze", "steeleaf", "damascus_steel", "silver", "mithril", "orichalcum", "ceruclase", "vulcanite", "steel", "celenegil", "arcticarmor", "platinum", "brass", "naga_scale", "tartarite", "adamantine", "shadow_iron", "amordrine", "desichalkos", "electrum", "inolashite", "copper"
        };

        for (int i = 0; i < armors.length; i++){
            int finalI = i;
            if (armors[i].equalsIgnoreCase("naga_scale")){
                RegistryObject<Item> BOOTS = ITEMS.register("naga_scale_boots", () -> new ArmorItem(ModArmorMaterial.EMERALD, EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
            }
            else {
                RegistryObject<Item> BOOTS = ITEMS.register(armors[i] + "_boots", () -> new ArmorItem(materials[finalI], EquipmentSlotType.FEET, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
            }
            RegistryObject<Item> LEGGINGS = ITEMS.register(armors[i] + "_leggings", () -> new ArmorItem(materials[finalI], EquipmentSlotType.LEGS, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
            if (!armors[i].equalsIgnoreCase("adamantine")){
                RegistryObject<Item> CHESTPLATE = ITEMS.register(armors[i] + "_chestplate", () -> new ArmorItem(materials[finalI], EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
            }
            if (!armors[i].equalsIgnoreCase("naga_scale")){
                RegistryObject<Item> HELMET = ITEMS.register(armors[i] + "_helmet", () -> new ArmorItem(materials[finalI], EquipmentSlotType.HEAD, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
            }

        }

        ITEMS.register(eventBus);

    }
}
