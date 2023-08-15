package fr.wahsarcraft.arakeri10.wahsarutils.Items.items;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import static java.lang.Math.max;

public class WahsarPotion extends Item {
    float healcount;

    public WahsarPotion(Properties properties, float healcount) {
        super(properties);
        this.healcount = healcount;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pUsedHand);
        if (pPlayer.getHealth() == pPlayer.getMaxHealth()) {
            return super.use(pLevel, pPlayer, pUsedHand);
        }
        itemstack.setCount(itemstack.getCount() - 1);
        pPlayer.setHealth(max(pPlayer.getMaxHealth(), pPlayer.getHealth() + this.healcount));

        return super.use(pLevel, pPlayer, pUsedHand);

    }
}
