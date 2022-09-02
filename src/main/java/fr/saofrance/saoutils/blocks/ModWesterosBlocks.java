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
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class ModWesterosBlocks{

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Main.MODID);

    //westeros flower

    public static final RegistryObject<FlowerBlock> BLUE_BELLS = registerBlock("blue_bells", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_FLAX = registerBlock("blue_flax", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_FORGETMENOTS = registerBlock("blue_forgetmenots", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_HYACINTH = registerBlock("blue_hyacinth", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_ORCHID = registerBlock("blue_orchid", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_SWAMP_BELLS = registerBlock("blue_swamp_bells", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> CRANBERRY = registerBlock("cranberry", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_CHICORY = registerBlock("blue_chicory", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));

    private static <T extends FlowerBlock>RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends FlowerBlock> void registerBlockItem(String name, RegistryObject<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().group(ModItemGroup.SAO_WESTEROS_GROUP)));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}