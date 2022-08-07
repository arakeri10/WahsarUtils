package fr.saofrance.saoutils.items;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;


public class SAOPotion extends Item {
    float healcount = 5.0f;

    public SAOPotion(Properties properties, float healcount) {
        super(properties);
        this.healcount = healcount;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, PlayerEntity playerIn, Hand handIn) {
        ItemStack itemStack = playerIn.getHeldItem(handIn);
        if (playerIn.getHealth() + healcount < playerIn.getMaxHealth()){
            itemStack.setCount(itemStack.getCount() - 1);
            playerIn.setHealth(playerIn.getHealth() + healcount);
        }
        return super.onItemRightClick(worldIn, playerIn, handIn);
    }
}
