package fr.saofrance.saoutils.secret.server.items;

import fr.saofrance.saoutils.Main;
import net.minecraft.item.Item;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class SecretItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Main.MODID);

    //public static final RegistryObject<Item> GHOST_BLOCK = ITEMS.register("ghost_block", () -> new SecretItem())
}
