package fr.saofrance.saoutils.item;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

public class ModItemGroup {

    public static final ItemGroup SAO_ITEM_GROUP = new ItemGroup("SAOUtilsItemsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

    public static final ItemGroup SAO_BLOCK_GROUP = new ItemGroup("SAOUtilsBlocksTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

    public static final ItemGroup SAO_SWORD_GROUP = new ItemGroup("SAOUtilsSwordsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

    public static final ItemGroup SAO_ARMOR_GROUP = new ItemGroup("SAOUtilsArmorsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

    public static final ItemGroup SAO_FOOD_GROUP = new ItemGroup("SAOUtilsFoodsTab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAO_LOGO.get());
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
            return new ItemStack(ModItems.SAO_LOGO.get());
        }
    };

}
