package fr.arakeri10.saoutils.items.groups;

import fr.arakeri10.saoutils.blocks.ModBlocks;
import fr.arakeri10.saoutils.blocks.ModFlower;
import fr.arakeri10.saoutils.items.items.ModItems;
import fr.arakeri10.saoutils.items.consumables.ModPotions;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

public class ModItemGroup {

    public static final ItemGroup SAO_ITEM_GROUP = new ItemGroup("SAOUtilsItemsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_INGOT.get());
        }
    };

    public static final ItemGroup SAO_BLOCK_GROUP = new ItemGroup("SAOUtilsBlocksTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModBlocks.ADAMANTINE_ORE.get());
        }
    };

    public static final ItemGroup SAO_SWORD_GROUP = new ItemGroup("SAOUtilsSwordsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_SWORD.get());
        }
    };

    public static final ItemGroup SAO_ARMOR_GROUP = new ItemGroup("SAOUtilsArmorsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_CHESTPLATE.get());
        }
    };

    public static final ItemGroup SAO_FOOD_GROUP = new ItemGroup("SAOUtilsFoodsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.MEAT.get());
        }
    };

    public static final ItemGroup SAO_TOOL_GROUP = new ItemGroup("SAOUtilsToolsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

    public static final ItemGroup SAO_POTION_GROUP = new ItemGroup("SAOUtilsPotionsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModPotions.MAGENTA_MINOR_POTION.get());
        }
    };

//    public static final ItemGroup SAO_SECRET_GROUP = new ItemGroup("SAOUtilsSecretsTab") {
//        @Override
//        public ItemStack createIcon() {
//            return new ItemStack(ModItems.SAO_LOGO.get());
//        }
//    };

    public static final ItemGroup SAO_FLOWER_GROUP = new ItemGroup("SAOUtilsFlowerTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModFlower.BLACK_MYSTICAL_FLOWER.get());
        }
    };

}
