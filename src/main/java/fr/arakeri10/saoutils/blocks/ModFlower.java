package fr.arakeri10.saoutils.blocks;

import fr.arakeri10.saoutils.SAOUtils;
import fr.arakeri10.saoutils.items.ModItemGroup;
import fr.arakeri10.saoutils.items.ModItems;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FlowerBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.potion.Effects;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class ModFlower{

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SAOUtils.MODID);

    // flower

    public static final RegistryObject<FlowerBlock> BLACK_MYSTICAL_FLOWER = registerBlock("black_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_MYSTICAL_FLOWER = registerBlock("blue_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BROWN_MYSTICAL_FLOWER = registerBlock("brown_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> CYAN_MYSTICAL_FLOWER = registerBlock("cyan_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> GRAY_MYSTICAL_FLOWER = registerBlock("gray_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> GREEN_MYSTICAL_FLOWER = registerBlock("green_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIGHT_BLUE_MYSTICAL_FLOWER = registerBlock("light_blue_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIGHT_GRAY_MYSTICAL_FLOWER = registerBlock("light_gray_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIME_MYSTICAL_FLOWER = registerBlock("lime_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> MAGENTA_MYSTICAL_FLOWER = registerBlock("magenta_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> ORANGE_MYSTICAL_FLOWER = registerBlock("orange_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> PINK_MYSTICAL_FLOWER = registerBlock("pink_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> PURPLE_MYSTICAL_FLOWER = registerBlock("purple_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> RED_MYSTICAL_FLOWER = registerBlock("red_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> WHITE_MYSTICAL_FLOWER = registerBlock("white_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> YELLOW_MYSTICAL_FLOWER = registerBlock("yellow_mystical_flower", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLACK_MUSHROOM = registerBlock("black_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BLUE_MUSHROOM = registerBlock("blue_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> BROWN_MUSHROOM = registerBlock("brown_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> CYAN_MUSHROOM = registerBlock("cyan_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> GRAY_MUSHROOM = registerBlock("gray_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> GREEN_MUSHROOM = registerBlock("green_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIGHT_GRAY_MUSHROOM = registerBlock("light_gray_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIGHT_BLUE_MUSHROOM = registerBlock("light_blue_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> LIME_MUSHROOM = registerBlock("lime_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> MAGENTA_MUSHROOM = registerBlock("magenta_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> ORANGE_MUSHROOM = registerBlock("orange_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> PINK_MUSHROOM = registerBlock("pink_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> PURPLE_MUSHROOM = registerBlock("purple_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> RED_MUSHROOM = registerBlock("red_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> WHITE_MUSHROOM = registerBlock("white_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));
    public static final RegistryObject<FlowerBlock> YELLOW_MUSHROOM = registerBlock("yellow_mushroom", () -> new FlowerBlock(Effects.HASTE, 7, AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.PLANT)));


    private static <T extends FlowerBlock>RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends FlowerBlock> void registerBlockItem(String name, RegistryObject<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().group(ModItemGroup.SAO_FLOWER_GROUP)));
    }

    public static void register(IEventBus eventBus){

        BLOCKS.register(eventBus);


    }
}