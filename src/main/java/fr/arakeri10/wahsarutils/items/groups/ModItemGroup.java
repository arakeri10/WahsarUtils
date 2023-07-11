package fr.arakeri10.wahsarutils.items.groups;

import fr.arakeri10.wahsarutils.blocks.ModBlocks;
import fr.arakeri10.wahsarutils.blocks.ModFlower;
import fr.arakeri10.wahsarutils.items.items.ModItems;
import fr.arakeri10.wahsarutils.items.consumables.ModPotions;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

public class ModItemGroup {

    public static final ItemGroup WAHSAR_ITEM_GROUP = new ItemGroup("WahsarUtilsItemsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_INGOT.get());
        }
    };

    public static final ItemGroup WAHSAR_BLOCK_GROUP = new ItemGroup("WahsarUtilsBlocksTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModBlocks.ADAMANTINE_ORE.get());
        }
    };

    public static final ItemGroup WAHSAR_SWORD_GROUP = new ItemGroup("WahsarUtilsSwordsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_SWORD.get());
        }
    };

    public static final ItemGroup WAHSAR_ARMOR_GROUP = new ItemGroup("WahsarUtilsArmorsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.ADAMANTINE_CHESTPLATE.get());
        }
    };

    public static final ItemGroup WAHSAR_FOOD_GROUP = new ItemGroup("WahsarUtilsFoodsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.MEAT.get());
        }
    };

    public static final ItemGroup WAHSAR_TOOL_GROUP = new ItemGroup("WahsarUtilsToolsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.WAHSAR_LOGO.get());
        }
    };

    public static final ItemGroup WAHSAR_POTION_GROUP = new ItemGroup("WahsarUtilsPotionsTab") {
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

    public static final ItemGroup WAHSAR_FLOWER_GROUP = new ItemGroup("WahsarUtilsFlowerTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModFlower.BLACK_MYSTICAL_FLOWER.get());
        }
    };

}