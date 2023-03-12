package fr.saofrance.saoutils.blocks;

import fr.saofrance.saoutils.Main;
import fr.saofrance.saoutils.items.ModItemGroup;
import fr.saofrance.saoutils.items.ModItems;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FlowerBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.potion.Effects;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.lwjgl.system.CallbackI;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Main.MODID);

    public static final RegistryObject<Block> ADAMANTINE_ORE = registerBlock("adamantine_ore", () -> new Block(AbstractBlock.Properties.create(Material.ROCK).harvestLevel(0).harvestTool(ToolType.PICKAXE).setRequiresTool().hardnessAndResistance(5f)));
    public static final RegistryObject<Block> LIGHT = registerBlock("light", () -> new Block(AbstractBlock.Properties.create(Material.ROCK).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel((state) -> {return 15;})));

    private static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().group(ModItemGroup.SAO_BLOCK_GROUP)));
    }

    public static void register(IEventBus eventBus){

        String[] blocks = new String[]{
                "alduorite_ore", "astral_silver_ore", "atlarus_ore", "carmot_ore", "ceruclase_ore", "copper_ore", "deep_iron_ore", "eximite_ore", "ignatius_ore", "infuscolium_ore", "kalendrite_ore", "lemurite_ore", "lutetium_ore", "magnesium_ore", "manganese_ore", "meutoite_ore", "midasium_ore", "mithril_ore", "orichalcum_ore", "osmium_ore", "oureclase_ore", "phosphorite_ore", "platinum_ore", "potash_ore", "prometheum_ore", "rubracium_ore", "saltpeter_ore", "sanguinite_ore", "shadow_iron_ore", "silver_ore", "sulfur_ore", "tar_ore", "tin_ore", "vulcanite_ore", "vyroxeres_ore", "zinc_ore", "sapphire_ore"
        };
        for (String block: blocks) {
            RegistryObject<Block> BLOCK = registerBlock(block, () -> new Block(AbstractBlock.Properties.create(Material.ROCK).harvestLevel(0).harvestTool(ToolType.PICKAXE).setRequiresTool().hardnessAndResistance(5f)));
        }

        BLOCKS.register(eventBus);
    }

}
