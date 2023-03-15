package fr.arakeri10.saoutils.secret.server.items;

import fr.arakeri10.saoutils.SAOUtils;
import net.minecraft.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class SecretItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SAOUtils.MODID);

    //public static final RegistryObject<Item> GHOST_BLOCK = ITEMS.register("ghost_block", () -> new SecretItem())
}
