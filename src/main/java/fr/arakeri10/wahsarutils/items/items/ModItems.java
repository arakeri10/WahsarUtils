package fr.arakeri10.wahsarutils.items.items;

import fr.arakeri10.wahsarutils.WahsarUtils;
import fr.arakeri10.wahsarutils.items.armors.ModArmorMaterial;
import fr.arakeri10.wahsarutils.items.groups.ModItemGroup;
import fr.arakeri10.wahsarutils.items.groups.ModItemTier;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;


public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WahsarUtils.MODID);

    //logo
    public static final RegistryObject<Item> WAHSAR_LOGO = ITEMS.register("logo", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTINE_INGOT = ITEMS.register("adamantine_ingot", () -> new Item(new Item.Properties().group(ModItemGroup.WAHSAR_ITEM_GROUP)));
    public static final RegistryObject<Item> ADAMANTINE_SWORD = ITEMS.register("adamantine_sword", () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, 6f, new Item.Properties().group(ModItemGroup.WAHSAR_SWORD_GROUP)));
    public static final RegistryObject<Item> MEAT = ITEMS.register("meat", () -> new Item(new Item.Properties().group(ModItemGroup.WAHSAR_FOOD_GROUP).food(new Food.Builder().saturation(0.5f).hunger(4).build())));

    public static final RegistryObject<Item> ADAMANTINE_CHESTPLATE = ITEMS.register("adamantine_chestplate", () -> new ArmorItem(ModArmorMaterial.ADAMANTINE, EquipmentSlotType.CHEST, new Item.Properties().group(ModItemGroup.WAHSAR_ARMOR_GROUP)));


    public static void register(IEventBus eventBus){


        String[] items = new String[]{
                "adamantine_dust", "quicksilver_dust", "rubracium_dust", "shadow_steel_dust", "silver_dust", "steel_dust", "sanguinite_dust", "shadow_iron_dust", "tartarite_dust", "thermite_dust", "tin_dust", "vulcanite_dust", "vyroxeres_dust", "zinc_dust", "lutetium_dust", "manganese_dust", "meutoite_dust", "midasium_dust", "mithril_dust", "orichalcum_dust", "osmium_dust", "oureclase_dust", "pixie_dust", "platinum_dust", "prometheum_dust", "damascus_steel_dust", "deep_iron_dust", "desichalkos_dust", "electrum_dust", "etherium_dust", "eximite_dust", "gold_dust", "haderoth_dust", "hepatizon_dust", "ignatius_dust", "infuscolium_dust", "inolashite_dust", "iron_dust", "kalendrite_dust", "krik_dust", "lemurite_dust", "alduorite_dust", "amordrine_dust", "angmallen_dust", "astral_silver_dust", "atlarus_dust", "black_steel_dust", "brass_dust", "bronze_dust", "carmot_dust", "celenegil_dust", "ceruclase_dust", "copper_dust", "dusteal", "dusted", "dustellow", "dustime", "dustink", "dustinky", "dustlack", "dustlue", "dustold", "dustreen", "dustrimson", "dusturple", "quicksilver_ingot", "rubracium_ingot", "sanguinite_ingot", "shadow_iron_ingot", "shadow_steel_ingot", "silver_ingot", "steel_ingot", "tartarite_ingot", "tin_ingot", "vulcanite_ingot", "vyroxeres_ingot", "zinc_ingot", "lutetium_ingot", "manganese_ingot", "meutoite_ingot", "midasium_ingot", "mithril_ingot", "orichalcum_ingot", "osmium_ingot", "oureclase_ingot", "platinum_ingot", "prometheum_ingot", "damascus_steel_ingot", "deep_iron_ingot", "desichalkos_ingot", "electrum_ingot", "etherium_ingot", "eximite_ingot", "haderoth_ingot", "hepatizon_ingot", "ignatius_ingot", "infuscolium_ingot", "inolashite_ingot", "kalendrite_ingot", "krik_ingot", "lemurite_ingot", "alduorite_ingot", "amordrine_ingot", "angmallen_ingot", "astral_silver_ingot", "atlarus_ingot", "black_steel_ingot", "brass_ingot", "bronze_ingot", "carmot_ingot", "celenegil_ingot", "ceruclase_ingot", "copper_ingot", "malachite", "adamantine_nugget", "quicksilver_nugget", "rubracium_nugget", "sanguinite_nugget", "shadow_iron_nugget", "shadow_steel_nugget", "silver_nugget", "steel_nugget", "tartarite_nugget", "tin_nugget", "vulcanite_nugget", "vyroxeres_nugget", "zinc_nugget", "lutetium_nugget", "manganese_nugget", "meutoite_nugget", "midasium_nugget", "mithril_nugget", "orichalcum_nugget", "osmium_nugget", "oureclase_nugget", "platinum_nugget", "prometheum_nugget", "damascus_steel_nugget", "deep_iron_nugget", "desichalkos_nugget", "electrum_nugget", "etherium_nugget", "eximite_nugget", "haderoth_nugget", "hepatizon_nugget", "ignatius_nugget", "infuscolium_nugget", "inolashite_nugget", "kalendrite_nugget", "krik_nugget", "lemurite_nugget", "alduorite_nugget", "amordrine_nugget", "angmallen_nugget", "astral_silver_nugget", "atlarus_nugget", "black_steel_nugget", "brass_nugget", "bronze_nugget", "carmot_nugget", "celenegil_nugget", "ceruclase_nugget", "copper_nugget", "greendye", "stonengot", "crystalbleu", "crystalnoir", "crystalorange", "crystalrouge", "crystalviolet", "sharded", "shardhite", "shardlue", "shardmber", "shardreen", "shardurple", "essence_aloeswood", "essence_apple", "essence_clam", "essence_frankincense", "essence_ice", "essence_lavender", "essence_mint", "essence_rose", "essence_sandalwood", "essence_vanilla", "essence_yuzu", "fragment_noir", "fragment_jaune", "fragment_orange", "fragment_cyan", "fragment_vert", "fragment_bleu", "fragment_magenta", "fragment_violet", "fragment_rose", "fragment_rouge", "naga_scale", "npc_sac", "npc_key_one", "npc_key_two", "npc_fire", "npc_skull", "npc_scroll", "npc_collar", "npc_mask", "alpha_fur", "amber", "amethyst", "oak_log", "acacia_log", "spruce_log", "birch_log", "kohls", "kilo_kohls", "mega_kohls", "giga_kohls", "tera_kohls", "peta_kohls", "small_spider", "gaia_ingot", "grass_horn", "leaves_horn", "snow_horn", "mint_leaf", "raw_leaf", "bandit_bag", "diamond_coin", "emerald_coin", "gold_coin", "wood_coin", "iron_coin", "bronze_coin", "stone_coin", "acacia_plank", "birch_plank", "oak_plank", "spruce_plank", "sapphire", "yellow_scroll", "white_scroll", "black_scroll", "blue_scroll", "green_hell", "red_hell", "blue_hell", "armor_stone", "sword_stone", "ectoplasm", "phoenix_feather", "cerf_horn", "armor_shard", "black_bear_cape", "brown_bear_cape", "white_bear_cape", "bear_skin_black", "bear_skin_brown", "bear_skin_white", "red_deathworm", "white_deathworm", "yellow_deathworm", "blood_bottle", "tears_bottle", "fire_dragon_blood", "hydra_fang", "hydra_venom", "ice_dragon_blood", "ironwood_raw", "magic_beans", "manuscript", "orange_larva", "green_larva", "pixie_wings", "scales_amythest", "scales_black", "scales_blue", "scales_bronze", "scales_copper", "scales_electric", "scales_gray", "scales_green", "scales_red", "scales_sapphire", "scales_silver", "scales_white", "sea_scales_blue", "sea_scales_bronze", "sea_scales_deepblue", "sea_scales_green", "sea_scales_purple", "sea_scales_red", "sea_scales_teal", "sea_serpent_tooth", "shiny_scales", "tower_relic", "transformation_powder", "troll_horn", "turkey_egg", "wolf_cape_arctic", "wolf_cape_black", "wolf_cape_brown", "wolf_cape_classic", "wolf_cape_red", "wolf_cape_timber", "wolf_pelt_arctic", "wolf_pelt_black", "wolf_pelt_brown", "wolf_pelt_red", "wolf_pelt_snowy", "wolf_pelt_timber", "ancient_coin", "element_air", "element_earth", "element_fire", "element_water", "big_gem_sapphire", "hammer", "heart", "money", "skull", "sledge_hammer", "spell_holy", "spell_ice", "spell_lightning", "spell_nature", "spell_arcane", "spell_dark", "spell_fire", "ancient_scroll", "artifact", "bag", "green_branche", "green_sheet", "green_fruit", "brown_leather", "red_leather", "gray_leather", "pink_leather", "orange_leather", "gland", "jerky_beef", "jerky_chicken", "jerky_monster", "jerky_mutton", "jerky_pork", "jerky_pufferfish", "jerky_rabbit", "angler_tooth", "silt_crab_claw"
        };

        for (String item: items) {
            ITEMS.register(item, () -> new Item(new Item.Properties().group(ModItemGroup.WAHSAR_ITEM_GROUP)));
        }



        String[] swords = new String[]{
                "vyroxeres_sword", "copper_sword", "ivory_sword", "stealeaf_sword", "bandit_glaive", "bandit_axe", "annealblade", "ceruclase_sword", "draconic_spear", "draconic_hammer", "mithril_sword", "prometheum_sword", "quicksilver_sword", "krik_sword", "oureclase_sword", "silver_sword", "steel_sword", "infected_sword", "nebuleuse_spear", "taurus_hammer", "bronze_spear", "bear_claw", "frost_warhammer", "bronze_glaive", "tartarite_sword", "vulcanite_sword", "treant_sword", "shadow_iron_sword", "amordrine_sword", "desichalkos_sword", "electrum_sword", "inolashite_sword", "epee_du_debutant", "epee_en_ivoire_classique", "epee_en_ivoire_exotique", "griffe_de_la_cockatrice_classique", "griffe_de_la_cockatrice_exotique", "dague_dent_de_sabre_classique", "dague_dent_de_sabre_exotique", "lame_des_nepenthes_classique", "lame_des_nepenthes_exotique", "katana_spectral_classique", "katana_spectral_exotique", "hache_du_lord_classique", "hache_du_lord_exotique", "epee_en_berylium_classique", "epee_en_berylium_exotique"

        };

        for (String sword: swords) {
            ITEMS.register(sword, () -> new SwordItem(ModItemTier.EQUILIBRAGE, 0, -2.4f, new Item.Properties().group(ModItemGroup.WAHSAR_SWORD_GROUP)));
        }



        String[] pickaxes = new String[]{
                "vyroxeres_pickaxe"

        };

        for (String pickaxe: pickaxes) {
            ITEMS.register(pickaxe, () -> new PickaxeItem(ModItemTier.EQUILIBRAGE, 0, -3f, new Item.Properties().group(ModItemGroup.WAHSAR_TOOL_GROUP)));
        }



        String[] axes = new String[]{
                "axe_three"

        };

        for (String axe: axes) {
            ITEMS.register(axe, () -> new AxeItem(ModItemTier.EQUILIBRAGE, 0, -3f, new Item.Properties().group(ModItemGroup.WAHSAR_TOOL_GROUP)));
        }



        ITEMS.register(eventBus);
    }
}