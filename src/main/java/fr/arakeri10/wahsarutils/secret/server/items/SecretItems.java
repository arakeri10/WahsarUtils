package fr.arakeri10.wahsarutils.secret.server.items;

import fr.arakeri10.wahsarutils.WahsarUtils;
import net.minecraft.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class SecretItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WahsarUtils.MODID);

    //public static final RegistryObject<Item> GHOST_BLOCK = ITEMS.register("ghost_block", () -> new SecretItem())
}
