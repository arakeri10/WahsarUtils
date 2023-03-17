package fr.arakeri10.saoutils.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;


public class SAOPotion extends Item {
    float healcount;

    public SAOPotion(Properties properties, float healcount) {
        super(properties);
        this.healcount = healcount;
    }

    @Override
    public @NotNull ActionResult<ItemStack> onItemRightClick(@NotNull World worldIn, PlayerEntity playerIn, @NotNull Hand handIn) {
        ItemStack itemStack = playerIn.getHeldItem(handIn);
        if (playerIn.getHealth() == playerIn.getMaxHealth()){
            return super.onItemRightClick(worldIn, playerIn, handIn);
        }
        itemStack.setCount(itemStack.getCount() - 1);
        playerIn.setHealth(playerIn.getHealth() + this.healcount);
        playerIn.getCooldownTracker().setCooldown(this, 20);

        return super.onItemRightClick(worldIn, playerIn, handIn);

    }
}
