package fr.wahsarcraft.arakeri10.wahsarutils.Items.item;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.materials.WahsarArmorMaterials;
import fr.wahsarcraft.arakeri10.wahsarutils.WahsarUtils;
import fr.wahsarcraft.arakeri10.wahsarutils.tab.WahsarTab;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class WahsarArmor {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WahsarUtils.MODID);

    public static void register(IEventBus eventBus) {

        WahsarArmorMaterials[] materials = new WahsarArmorMaterials[]{
                WahsarArmorMaterials.VYROXERES, WahsarArmorMaterials.BRONZE, WahsarArmorMaterials.STEELEAF, WahsarArmorMaterials.DAMASCUS_STEEL, WahsarArmorMaterials.SILVER, WahsarArmorMaterials.MITHRIL, WahsarArmorMaterials.ORICHALCUM, WahsarArmorMaterials.CERUCLASE, WahsarArmorMaterials.VULCANITE, WahsarArmorMaterials.STEEL, WahsarArmorMaterials.CELENEGIL, WahsarArmorMaterials.ARCTICARMOR, WahsarArmorMaterials.PLATINUM, WahsarArmorMaterials.BRASS, WahsarArmorMaterials.NAGA, WahsarArmorMaterials.TARTARITE, WahsarArmorMaterials.ADAMANTINE, WahsarArmorMaterials.SHADOW_IRON, WahsarArmorMaterials.AMORDRINE, WahsarArmorMaterials.DESICHALKOS, WahsarArmorMaterials.ELECTRUM, WahsarArmorMaterials.INOLASHITE, WahsarArmorMaterials.COPPER
        };

        String[] armors = new String[]{
                "vyroxeres", "bronze", "steeleaf", "damascus_steel", "silver", "mithril", "orichalcum", "ceruclase", "vulcanite", "steel", "celenegil", "arcticarmor", "platinum", "brass", "naga_scale", "tartarite", "adamantine", "shadow_iron", "amordrine", "desichalkos", "electrum", "inolashite", "copper"
        };

        for (int i = 0; i < armors.length; i++) {
            int finalI = i;
            if (armors[i].equalsIgnoreCase("naga_scale")) {
                ITEMS.register("naga_scale_boots", () -> new ArmorItem(WahsarArmorMaterials.EMERALD, EquipmentSlot.FEET, new Item.Properties().tab(WahsarTab.WAHSAR_ARMORS_TAB)));
            } else {
                ITEMS.register(armors[i] + "_boots", () -> new ArmorItem(materials[finalI], EquipmentSlot.FEET, new Item.Properties().tab(WahsarTab.WAHSAR_ARMORS_TAB)));
            }
            ITEMS.register(armors[i] + "_leggings", () -> new ArmorItem(materials[finalI], EquipmentSlot.LEGS, new Item.Properties().tab(WahsarTab.WAHSAR_ARMORS_TAB)));
            if (!armors[i].equalsIgnoreCase("adamantine")) {
                ITEMS.register(armors[i] + "_chestplate", () -> new ArmorItem(materials[finalI], EquipmentSlot.CHEST, new Item.Properties().tab(WahsarTab.WAHSAR_ARMORS_TAB)));
            }
            if (!armors[i].equalsIgnoreCase("naga_scale")) {
                ITEMS.register(armors[i] + "_helmet", () -> new ArmorItem(materials[finalI], EquipmentSlot.HEAD, new Item.Properties().tab(WahsarTab.WAHSAR_ARMORS_TAB)));
            }

        }

        ITEMS.register(eventBus);

    }
}
