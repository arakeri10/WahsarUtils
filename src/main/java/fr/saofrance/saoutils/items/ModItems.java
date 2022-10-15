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



    //Dust
    public static final RegistryObject<Item> ADAMANTINE_DUST = ITEMS.register("adamantine_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> QUICKSILVER_DUST = ITEMS.register("quicksilver_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RUBRACIUM_DUST = ITEMS.register("rubracium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SANGUINITE_DUST = ITEMS.register("sanguinite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_DUST = ITEMS.register("shadow_iron_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_STEEL_DUST = ITEMS.register("shadow_steel_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SILVER_DUST = ITEMS.register("silver_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> STEEL_DUST = ITEMS.register("steel_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TARTARITE_DUST = ITEMS.register("tartarite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> THERMITE_DUST = ITEMS.register("thermite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TIN_DUST = ITEMS.register("tin_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VULCANITE_DUST = ITEMS.register("vulcanite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VYROXERES_DUST = ITEMS.register("vyroxeres_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ZINC_DUST = ITEMS.register("zinc_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LUTETIUM_DUST = ITEMS.register("lutetium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MANGANESE_DUST = ITEMS.register("manganese_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MEUTOITE_DUST = ITEMS.register("meutoite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MIDASIUM_DUST = ITEMS.register("midasium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MITHRIL_DUST = ITEMS.register("mithril_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_DUST = ITEMS.register("orichalcum_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OSMIUM_DUST = ITEMS.register("osmium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OURECLASE_DUST = ITEMS.register("oureclase_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PIXIE_DUST = ITEMS.register("pixie_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PLATINUM_DUST = ITEMS.register("platinum_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PROMETHEUM_DUST = ITEMS.register("prometheum_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_DUST = ITEMS.register("damascus_steel_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DEEP_IRON_DUST = ITEMS.register("deep_iron_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_DUST = ITEMS.register("desichalkos_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_DUST = ITEMS.register("electrum_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ETHRERIUM_DUST = ITEMS.register("etherium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> EXIMITE_DUST = ITEMS.register("eximite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GOLD_DUST = ITEMS.register("gold_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HADEROTH_DUST = ITEMS.register("haderoth_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HEPATIZON_DUST = ITEMS.register("hepatizon_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IGNATIUS_DUST = ITEMS.register("ignatius_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INFUSCOLIUM_DUST = ITEMS.register("infuscolium_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_DUST = ITEMS.register("inolashite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IRON_DUST = ITEMS.register("iron_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KALENDRITE_DUST = ITEMS.register("kalendrite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KRIK_DUST = ITEMS.register("krik_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LEMURITE_DUST = ITEMS.register("lemurite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ALDUORITE_DUST = ITEMS.register("alduorite_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_DUST = ITEMS.register("amordrine_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ANGMALLEN_DUST = ITEMS.register("angmallen_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ASTRAL_SILVER_DUST = ITEMS.register("astral_silver_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ATLARUS_DUST = ITEMS.register("atlarus_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLACK_STEEL_DUST = ITEMS.register("black_steel_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRASS_DUST = ITEMS.register("brass_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRONZE_DUST = ITEMS.register("bronze_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CARMOT_DUST = ITEMS.register("carmot_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_DUST = ITEMS.register("celenegil_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_DUST = ITEMS.register("ceruclase_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> COPPER_DUST = ITEMS.register("copper_dust", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTEAL = ITEMS.register("dusteal", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTED = ITEMS.register("dusted", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTELLOW = ITEMS.register("dustellow", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTIME = ITEMS.register("dustime", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTINK = ITEMS.register("dustink", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTINKY = ITEMS.register("dustinky", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTLACK = ITEMS.register("dustlack", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTLUE = ITEMS.register("dustlue", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTOLD = ITEMS.register("dustold", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTREEN = ITEMS.register("dustreen", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTRIMSON = ITEMS.register("dustrimson", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DUSTURPLE = ITEMS.register("dusturple", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));


    //ingot
    public static final RegistryObject<Item> ADAMANTINE_INGOT = ITEMS.register("adamantine_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> QUICKSILVER_INGOT = ITEMS.register("quicksilver_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RUBRACIUM_INGOT = ITEMS.register("rubracium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SANGUINITE_INGOT = ITEMS.register("sanguinite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_INGOT = ITEMS.register("shadow_iron_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_STEEL_INGOT = ITEMS.register("shadow_steel_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SILVER_INGOT = ITEMS.register("silver_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> STEEL_INGOT = ITEMS.register("steel_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TARTARITE_INGOT = ITEMS.register("tartarite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TIN_INGOT = ITEMS.register("tin_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VULCANITE_INGOT = ITEMS.register("vulcanite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VYROXERES_INGOT = ITEMS.register("vyroxeres_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ZINC_INGOT = ITEMS.register("zinc_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LUTETIUM_INGOT = ITEMS.register("lutetium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MANGANESE_INGOT = ITEMS.register("manganese_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MEUTOITE_INGOT = ITEMS.register("meutoite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MIDASIUM_INGOT = ITEMS.register("midasium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MITHRIL_INGOT = ITEMS.register("mithril_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_INGOT = ITEMS.register("orichalcum_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OSMIUM_INGOT = ITEMS.register("osmium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OURECLASE_INGOT = ITEMS.register("oureclase_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PLATINUM_INGOT = ITEMS.register("platinum_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PROMETHEUM_INGOT = ITEMS.register("prometheum_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_INGOT = ITEMS.register("damascus_steel_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DEEP_IRON_INGOT = ITEMS.register("deep_iron_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_INGOT = ITEMS.register("desichalkos_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_INGOT = ITEMS.register("electrum_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ETHRERIUM_INGOT = ITEMS.register("etherium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> EXIMITE_INGOT = ITEMS.register("eximite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HADEROTH_INGOT = ITEMS.register("haderoth_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HEPATIZON_INGOT = ITEMS.register("hepatizon_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IGNATIUS_INGOT = ITEMS.register("ignatius_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INFUSCOLIUM_INGOT = ITEMS.register("infuscolium_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_INGOT = ITEMS.register("inolashite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KALENDRITE_INGOT = ITEMS.register("kalendrite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KRIK_INGOT = ITEMS.register("krik_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LEMURITE_INGOT = ITEMS.register("lemurite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ALDUORITE_INGOT = ITEMS.register("alduorite_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_INGOT = ITEMS.register("amordrine_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ANGMALLEN_INGOT = ITEMS.register("angmallen_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ASTRAL_SILVER_INGOT = ITEMS.register("astral_silver_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ATLARUS_INGOT = ITEMS.register("atlarus_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLACK_STEEL_INGOT = ITEMS.register("black_steel_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRASS_INGOT = ITEMS.register("brass_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRONZE_INGOT = ITEMS.register("bronze_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CARMOT_INGOT = ITEMS.register("carmot_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_INGOT = ITEMS.register("celenegil_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_INGOT = ITEMS.register("ceruclase_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> COPPER_INGOT = ITEMS.register("copper_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MALACHITE = ITEMS.register("malachite", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));


    //Nugget
    public static final RegistryObject<Item> ADAMANTINE_NUGGET = ITEMS.register("adamantine_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> QUICKSILVER_NUGGET = ITEMS.register("quicksilver_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RUBRACIUM_NUGGET = ITEMS.register("rubracium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SANGUINITE_NUGGET = ITEMS.register("sanguinite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_NUGGET = ITEMS.register("shadow_iron_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHADOW_STEEL_NUGGET = ITEMS.register("shadow_steel_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SILVER_NUGGET = ITEMS.register("silver_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> STEEL_NUGGET = ITEMS.register("steel_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TARTARITE_NUGGET = ITEMS.register("tartarite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TIN_NUGGET = ITEMS.register("tin_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VULCANITE_NUGGET = ITEMS.register("vulcanite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> VYROXERES_NUGGET = ITEMS.register("vyroxeres_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ZINC_NUGGET = ITEMS.register("zinc_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LUTETIUM_NUGGET = ITEMS.register("lutetium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MANGANESE_NUGGET = ITEMS.register("manganese_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MEUTOITE_NUGGET = ITEMS.register("meutoite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MIDASIUM_NUGGET = ITEMS.register("midasium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MITHRIL_NUGGET = ITEMS.register("mithril_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ORICHALCUM_NUGGET = ITEMS.register("orichalcum_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OSMIUM_NUGGET = ITEMS.register("osmium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OURECLASE_NUGGET = ITEMS.register("oureclase_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PLATINUM_NUGGET = ITEMS.register("platinum_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PROMETHEUM_NUGGET = ITEMS.register("prometheum_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DAMASCUS_STEEL_NUGGET = ITEMS.register("damascus_steel_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DEEP_IRON_NUGGET = ITEMS.register("deep_iron_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_NUGGET = ITEMS.register("desichalkos_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_NUGGET = ITEMS.register("electrum_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ETHRERIUM_NUGGET = ITEMS.register("etherium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> EXIMITE_NUGGET = ITEMS.register("eximite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HADEROTH_NUGGET = ITEMS.register("haderoth_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HEPATIZON_NUGGET = ITEMS.register("hepatizon_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IGNATIUS_NUGGET = ITEMS.register("ignatius_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INFUSCOLIUM_NUGGET = ITEMS.register("infuscolium_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_NUGGET = ITEMS.register("inolashite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KALENDRITE_NUGGET = ITEMS.register("kalendrite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KRIK_NUGGET = ITEMS.register("krik_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LEMURITE_NUGGET = ITEMS.register("lemurite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ALDUORITE_NUGGET = ITEMS.register("alduorite_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_NUGGET = ITEMS.register("amordrine_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ANGMALLEN_NUGGET = ITEMS.register("angmallen_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ASTRAL_SILVER_NUGGET = ITEMS.register("astral_silver_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ATLARUS_NUGGET = ITEMS.register("atlarus_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLACK_STEEL_NUGGET = ITEMS.register("black_steel_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRASS_NUGGET = ITEMS.register("brass_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRONZE_NUGGET = ITEMS.register("bronze_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CARMOT_NUGGET = ITEMS.register("carmot_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CELENEGIL_NUGGET = ITEMS.register("celenegil_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_NUGGET = ITEMS.register("ceruclase_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> COPPER_NUGGET = ITEMS.register("copper_nugget", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));



    //Item divers
    public static final RegistryObject<Item> GREENDYE = ITEMS.register("greendye", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> STONENGOT = ITEMS.register("stonengot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CRYSTALBLUE = ITEMS.register("crystalbleu", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CRYSTALNOIR = ITEMS.register("crystalnoir", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CRYSTALORANGE = ITEMS.register("crystalorange", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CRYSTALROUGE = ITEMS.register("crystalrouge", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CRYSTALVIOLET = ITEMS.register("crystalviolet", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDED = ITEMS.register("sharded", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDHITE = ITEMS.register("shardhite", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDLUE = ITEMS.register("shardlue", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDMBER = ITEMS.register("shardmber", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDREEN = ITEMS.register("shardreen", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHARDURPLE = ITEMS.register("shardurple", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_ALOESWOOD = ITEMS.register("essence_aloeswood", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_APPLE = ITEMS.register("essence_apple", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_CLAM = ITEMS.register("essence_clam", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_FRANKINCENSE = ITEMS.register("essence_frankincense", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_ICE = ITEMS.register("essence_ice", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_LAVENDER = ITEMS.register("essence_lavender", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_MINT = ITEMS.register("essence_mint", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_ROSE = ITEMS.register("essence_rose", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_SANDALWOOD = ITEMS.register("essence_sandalwood", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_VANILLA = ITEMS.register("essence_vanilla", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ESSENCE_YUZU = ITEMS.register("essence_yuzu", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_NOIR = ITEMS.register("fragment_noir", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_JAUNE = ITEMS.register("fragment_jaune", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_ORANGE = ITEMS.register("fragment_orange", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_CYAN = ITEMS.register("fragment_cyan", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_VERT = ITEMS.register("fragment_vert", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_BLEU = ITEMS.register("fragment_bleu", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_MAGENTA = ITEMS.register("fragment_magenta", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_VIOLET = ITEMS.register("fragment_violet", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_ROSE = ITEMS.register("fragment_rose", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FRAGMENT_ROUGE = ITEMS.register("fragment_rouge", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NAGA_SCALE = ITEMS.register("naga_scale", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_SAC = ITEMS.register("npc_sac", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_KEY_ONE = ITEMS.register("npc_key_one", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_KEY_TWO = ITEMS.register("npc_key_two", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_FIRE = ITEMS.register("npc_fire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_SKULL = ITEMS.register("npc_skull", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_SCROLL = ITEMS.register("npc_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_COLLAR = ITEMS.register("npc_collar", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> NPC_MASK = ITEMS.register("npc_mask", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));

    public static final RegistryObject<Item> ALPHA_FUR = ITEMS.register("alpha_fur", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> AMBER = ITEMS.register("amber", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> AMETHYST = ITEMS.register("amethyst", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OAK_LOG = ITEMS.register("oak_log", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ACACIA_LOG = ITEMS.register("acacia_log", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPRUCE_LOG = ITEMS.register("spruce_log", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BIRCH_LOG = ITEMS.register("birch_log", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KOHLS = ITEMS.register("kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> KILO_KOHLS = ITEMS.register("kilo_kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MEGA_KOHLS = ITEMS.register("mega_kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GIGA_KOHLS = ITEMS.register("giga_kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TERA_KOHLS = ITEMS.register("tera_kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PETA_KOHLS = ITEMS.register("peta_kohls", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SMALL_SPIDER = ITEMS.register("small_spider", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GAIA_INGOT = ITEMS.register("gaia_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GRASS_HORN = ITEMS.register("grass_horn", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> LEAVES_HORN = ITEMS.register("leaves_horn", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SNOW_HORN = ITEMS.register("snow_horn", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MINT_LEAF = ITEMS.register("mint_leaf", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RAW_LEAF = ITEMS.register("raw_leaf", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BANDIT_BAG = ITEMS.register("bandit_bag", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> DIAMOND_COIN = ITEMS.register("diamond_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> EMERALD_COIN = ITEMS.register("emerald_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GOLD_COIN = ITEMS.register("gold_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOOD_COIN = ITEMS.register("wood_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IRON_COIN = ITEMS.register("iron_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BRONZE_COIN = ITEMS.register("bronze_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> STONE_COIN = ITEMS.register("stone_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ACACIA_PLANK = ITEMS.register("acacia_plank", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BIRCH_PLANK = ITEMS.register("birch_plank", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> OAK_PLANK = ITEMS.register("oak_plank", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPRUCE_PLANK = ITEMS.register("spruce_plank", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SAPPHIRE = ITEMS.register("sapphire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> YELLOW_SCROLL = ITEMS.register("yellow_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WHITE_SCROLL = ITEMS.register("white_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLACK_SCROLL = ITEMS.register("black_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLUE_SCROLL = ITEMS.register("blue_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GREEN_HELL = ITEMS.register("green_hell", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RED_HELL = ITEMS.register("red_hell", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLUE_HELL = ITEMS.register("blue_hell", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ARMOR_STONE = ITEMS.register("armor_stone", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SWORD_STONE = ITEMS.register("sword_stone", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ECTOPLASM = ITEMS.register("ectoplasm", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));

    public static final RegistryObject<Item> PHOENIX_FEATHER = ITEMS.register("phoenix_feather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> CERF_HORN = ITEMS.register("cerf_horn", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ARMOR_SHARD = ITEMS.register("armor_shard", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLACK_BEAR_CAPE = ITEMS.register("black_bear_cape", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BROWN_BEAR_CAPE = ITEMS.register("brown_bear_cape", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WHITE_BEAR_CAPE = ITEMS.register("white_bear_cape", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BEAR_SKIN_BLACK = ITEMS.register("bear_skin_black", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BEAR_SKIN_BROWN = ITEMS.register("bear_skin_brown", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BEAR_SKIN_WHITE = ITEMS.register("bear_skin_white", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RED_DEATHWORM = ITEMS.register("red_deathworm", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WHITE_DEATHWORM = ITEMS.register("white_deathworm", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> YELLOW_DEATHWORM = ITEMS.register("yellow_deathworm", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BLOOD_BOTTLE = ITEMS.register("blood_bottle", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TEARS_BOTTLE = ITEMS.register("tears_bottle", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> FIRE_DRAGON_BLOOD = ITEMS.register("fire_dragon_blood", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HYDRA_FANG = ITEMS.register("hydra_fang", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HYDRA_VENOM = ITEMS.register("hydra_venom", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ICE_DRAGON_BLOOD = ITEMS.register("ice_dragon_blood", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> IRONWOOD_RAW = ITEMS.register("ironwood_raw", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MAGIC_BEANS = ITEMS.register("magic_beans", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MANUSCRIPT = ITEMS.register("manuscript", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ORANGE_LARVA = ITEMS.register("orange_larva", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GREEN_LARVA = ITEMS.register("green_larva", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PIXIE_WINGS = ITEMS.register("pixie_wings", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_AMYTHEST = ITEMS.register("scales_amythest", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_BLACK = ITEMS.register("scales_black", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_BLUE = ITEMS.register("scales_blue", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_BRONZE = ITEMS.register("scales_bronze", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_COPPER = ITEMS.register("scales_copper", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_ELECTRIC = ITEMS.register("scales_electric", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_GRAY = ITEMS.register("scales_gray", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_GREEN = ITEMS.register("scales_green", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_RED = ITEMS.register("scales_red", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_SAPPHIRE = ITEMS.register("scales_sapphire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_SILVER = ITEMS.register("scales_silver", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SCALES_WHITE = ITEMS.register("scales_white", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_BLUE = ITEMS.register("sea_scales_blue", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_BRONZE = ITEMS.register("sea_scales_bronze", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_DEEPBLUE = ITEMS.register("sea_scales_deepblue", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_GREEN = ITEMS.register("sea_scales_green", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_PURPLE = ITEMS.register("sea_scales_purple", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_RED = ITEMS.register("sea_scales_red", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SCALES_TEAL = ITEMS.register("sea_scales_teal", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SEA_SERPENT_TOOTH = ITEMS.register("sea_serpent_tooth", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SHINY_SCALES = ITEMS.register("shiny_scales", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TOWER_RELIC = ITEMS.register("tower_relic", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TRANSFORMATION_POWDER = ITEMS.register("transformation_powder", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TROLL_HORN = ITEMS.register("troll_horn", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> TURKEY_EGG = ITEMS.register("turkey_egg", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_ARCTIC = ITEMS.register("wolf_cape_arctic", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_BLACK = ITEMS.register("wolf_cape_black", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_BROWN = ITEMS.register("wolf_cape_brown", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_CLASSIC = ITEMS.register("wolf_cape_classic", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_RED = ITEMS.register("wolf_cape_red", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_CAPE_TIMBER = ITEMS.register("wolf_cape_timber", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_ARCTIC = ITEMS.register("wolf_pelt_arctic", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_BLACK = ITEMS.register("wolf_pelt_black", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_BROWN = ITEMS.register("wolf_pelt_brown", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_RED = ITEMS.register("wolf_pelt_red", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_SNOWY = ITEMS.register("wolf_pelt_snowy", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> WOLF_PELT_TIMBER = ITEMS.register("wolf_pelt_timber", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));

    public static final RegistryObject<Item> ANCIENT_COIN = ITEMS.register("ancient_coin", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELEMENT_AIR = ITEMS.register("element_air", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELEMENT_EARTH = ITEMS.register("element_earth", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELEMENT_FIRE = ITEMS.register("element_fire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ELEMENT_WATER = ITEMS.register("element_water", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BIG_GEM_SAPPHIRE = ITEMS.register("big_gem_sapphire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HAMMER = ITEMS.register("hammer", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> HEART = ITEMS.register("heart", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> MONEY = ITEMS.register("money", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SKULL = ITEMS.register("skull", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SLEDGE_HAMMER = ITEMS.register("sledge_hammer", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_HOLY = ITEMS.register("spell_holy", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_ICE = ITEMS.register("spell_ice", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_LIGHTNING = ITEMS.register("spell_lightning", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_NATURE = ITEMS.register("spell_nature", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_ARCANE = ITEMS.register("spell_arcane", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_DARK = ITEMS.register("spell_dark", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SPELL_FIRE = ITEMS.register("spell_fire", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ANCIENT_SCROLL = ITEMS.register("ancient_scroll", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ARTIFACT = ITEMS.register("artifact", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BAG = ITEMS.register("bag", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GREEN_BRANCHE = ITEMS.register("green_branche", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GREEN_SHEET = ITEMS.register("green_sheet", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GREEN_FRUIT = ITEMS.register("green_fruit", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> BROWN_LEATHER = ITEMS.register("brown_leather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> RED_LEATHER = ITEMS.register("red_leather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GRAY_LEATHER = ITEMS.register("gray_leather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> PINK_LEATHER = ITEMS.register("pink_leather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ORANGE_LEATHER = ITEMS.register("orange_leather", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> GLAND = ITEMS.register("gland", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_BEEF = ITEMS.register("jerky_beef", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_CHICKEN = ITEMS.register("jerky_chicken", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_MONSTER = ITEMS.register("jerky_monster", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_MUTTON = ITEMS.register("jerky_mutton", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_PORK = ITEMS.register("jerky_pork", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_PUFFERFISH = ITEMS.register("jerky_pufferfish", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> JERKY_RABBIT = ITEMS.register("jerky_rabbit", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> ANGLER_TOOTH = ITEMS.register("angler_tooth", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));
    public static final RegistryObject<Item> SILT_CRAB_CLAW = ITEMS.register("silt_crab_claw", () -> new Item(new Item.Properties().group(ModItemGroup.SAO_ITEM_GROUP)));






    //Sword
    public static final RegistryObject<Item> VYROXERES_SWORD = ITEMS.register("vyroxeres_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));

    public static final RegistryObject<Item> COPPER_SWORD = ITEMS.register("copper_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> IVORY_SWORD = ITEMS.register("ivory_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> STEALEAF_SWORD = ITEMS.register("stealeaf_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> BANDIT_GLAIVE = ITEMS.register("bandit_glaive", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> BANDIT_AXE = ITEMS.register("bandit_axe", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> ANNEALBLADE = ITEMS.register("annealblade", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> CERUCLASE_SWORD = ITEMS.register("ceruclase_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> DRACONIC_SPEAR = ITEMS.register("draconic_spear", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> DRACONIC_HAMMER = ITEMS.register("draconic_hammer", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_SWORD = ITEMS.register("adamantine_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> MITHRIL_SWORD = ITEMS.register("mithril_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> PROMETHEUM_SWORD = ITEMS.register("prometheum_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> QUICKSILVER_SWORD = ITEMS.register("quicksilver_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> KRIK_SWORD = ITEMS.register("krik_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> OURECLASE_SWORD = ITEMS.register("oureclase_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> SILVER_SWORD = ITEMS.register("silver_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> STEEL_SWORD = ITEMS.register("steel_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> INFECTED_SWORD = ITEMS.register("infected_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> NEBULEUSE_SPEAR = ITEMS.register("nebuleuse_spear", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> TAURUS_HAMMER = ITEMS.register("taurus_hammer", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> BRONZE_SPEAR = ITEMS.register("bronze_spear", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> BEAR_CLAW = ITEMS.register("bear_claw", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> FROST_WARHAMMER = ITEMS.register("frost_warhammer", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> BRONZE_GLAIVE = ITEMS.register("bronze_glaive", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> TARTARITE_SWORD = ITEMS.register("tartarite_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> VULCANITE_SWORD = ITEMS.register("vulcanite_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> TREANT_SWORD = ITEMS.register("treant_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> SHADOW_IRON_SWORD = ITEMS.register("shadow_iron_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> AMORDRINE_SWORD = ITEMS.register("amordrine_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> DESICHALKOS_SWORD = ITEMS.register("desichalkos_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> ELECTRUM_SWORD = ITEMS.register("electrum_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));
    public static final RegistryObject<Item> INOLASHITE_SWORD = ITEMS.register("inolashite_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.SAO_SWORD_GROUP)));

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
    public static final RegistryObject<Item> ADAMANTINE_CHESTPLATE = ITEMS.register("adamantine_chestplate", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.SAO_ARMOR_GROUP)));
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



//    public static void overwriteJson(String playerName, UUID playerID, JSONObject jsonObject) {
//        try (FileWriter file = new FileWriter(ReturnPath() + playerID + ".json")) {
//            file.write(jsonObject.toJSONString());
//            file.flush();
//        } catch (IOException e) {
//            WriteNewUserAccount(playerName, playerID);
//            e.printStackTrace();
//        }
//    }
//    public static void WriteNewUserAccount(String playerName, UUID playerID) {
//        JSONObject obj = new JSONObject();
//        String currentId = playerID.toString();
//        obj.put("Player-Name", playerName);
//        obj.put("UUID", currentId);
//        obj.put("classe", "default");
//        obj.put("skill1", 0);
//        obj.put("skill2", 0);
//        obj.put("ulti", 0);
//        obj.put("pts", 0);
//
//        try (FileWriter file = new FileWriter(ReturnPath() + currentId + ".json")) {
//            file.write(obj.toJSONString());
//            file.flush();
//        } catch (IOException e) {
//            System.err.println("EPICKEXP : Emplacement du fichier invalide !");
//        }
//    }



    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
