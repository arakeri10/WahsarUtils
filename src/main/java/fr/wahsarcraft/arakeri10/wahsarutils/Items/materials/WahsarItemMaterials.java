package fr.wahsarcraft.arakeri10.wahsarutils.Items.materials;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class WahsarItemMaterials {

    public static final ForgeTier BASE = new ForgeTier(0, 10000, 2.0f, 0.0f, 0, BlockTags.NEEDS_DIAMOND_TOOL, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get()));
}
