package fr.wahsarcraft.arakeri10.wahsarutils.tab;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarPotions;
import fr.wahsarcraft.arakeri10.wahsarutils.blocks.WahsarBlock;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class WahsarTab {

    public static final CreativeModeTab WAHSAR_ITEMS_TAB = new CreativeModeTab("wahsaritems") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarItem.ADAMANTINE_INGOT.get());
        }
    };

    public static final CreativeModeTab WAHSAR_SWORD_TAB = new CreativeModeTab("wahsarswords") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarItem.ADAMANTINE_SWORD.get());
        }
    };

    public static final CreativeModeTab WAHSAR_ARMORS_TAB = new CreativeModeTab("wahsararmors") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarItem.ADAMANTINE_CHESTPLATE.get());
        }
    };

    public static final CreativeModeTab WAHSAR_FOODS_TAB = new CreativeModeTab("wahsarfoods") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarItem.MEAT.get());
        }
    };

    public static final CreativeModeTab WAHSAR_POTIONS_TAB = new CreativeModeTab("wahsarpotions") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarPotions.MAGENTA_MINOR_POTION.get());
        }
    };

    public static final CreativeModeTab WAHSAR_BLOCKS_TAB = new CreativeModeTab("wahsarblocks") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(WahsarBlock.ADAMANTINE_ORE.get());
        }
    };

    public static final CreativeModeTab WAHSAR_FLOWER_TAB = new CreativeModeTab("wahsarflowers") {
        @Override
        public ItemStack makeIcon() {
            //return new ItemStack(WahsarFlower.CYAN_MYSTICAL_FLOWER.get());
            return new ItemStack(Items.POPPY);
        }
    };
}
