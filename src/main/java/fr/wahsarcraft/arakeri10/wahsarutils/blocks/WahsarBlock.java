package fr.wahsarcraft.arakeri10.wahsarutils.blocks;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import fr.wahsarcraft.arakeri10.wahsarutils.WahsarUtils;
import fr.wahsarcraft.arakeri10.wahsarutils.tab.WahsarTab;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class WahsarBlock {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, WahsarUtils.MODID);

    public static final RegistryObject<Block> ADAMANTINE_ORE = registerBlock("adamantine_ore", () -> new Block(BlockBehaviour.Properties.of(Material.STONE).strength(5f, 5f)));
    public static final RegistryObject<Block> LIGHT = registerBlock("light", () -> new Block(BlockBehaviour.Properties.of(Material.STONE).noCollission().instabreak().lightLevel((state) -> {
        return 15;
    })));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        WahsarItem.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(WahsarTab.WAHSAR_BLOCKS_TAB)));
    }

    public static void register(IEventBus eventBus) {

        String[] blocks = new String[]{
                "alduorite_ore", "astral_silver_ore", "atlarus_ore", "carmot_ore", "ceruclase_ore", "copper_ore", "deep_iron_ore", "eximite_ore", "ignatius_ore", "infuscolium_ore", "kalendrite_ore", "lemurite_ore", "lutetium_ore", "magnesium_ore", "manganese_ore", "meutoite_ore", "midasium_ore", "mithril_ore", "orichalcum_ore", "osmium_ore", "oureclase_ore", "phosphorite_ore", "platinum_ore", "potash_ore", "prometheum_ore", "rubracium_ore", "saltpeter_ore", "sanguinite_ore", "shadow_iron_ore", "silver_ore", "sulfur_ore", "tar_ore", "tin_ore", "vulcanite_ore", "vyroxeres_ore", "zinc_ore", "sapphire_ore"
        };
        for (String block : blocks) {
            registerBlock(block, () -> new Block(BlockBehaviour.Properties.of(Material.STONE).strength(5f, 5f)));
        }

        BLOCKS.register(eventBus);
    }
}
