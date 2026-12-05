package net.elsewhere.horizons.item;

import net.elsewhere.horizons.Horizons;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Horizons.MOD_ID);

    // ==== HORIZONS TAB ====
    // Icons
    public static final RegistryObject<Item> BOUNDBREAK_ICON = ITEMS.register("boundbreak_icon",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DOWN_ICON = ITEMS.register("down_icon",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> UP_ICON = ITEMS.register("up_icon",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PERDU_ICON = ITEMS.register("perdu_icon",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ROBOT_ICON = ITEMS.register("robot_icon",
            () -> new Item(new Item.Properties()));
    // Tools
    // Items
    public static final RegistryObject<Item> EASTER_EGG = ITEMS.register("easter_egg",
            () -> new Item(new Item.Properties()));


    // ==== MEDICAL TAB ====

    // ==== WORLD LORE TAB ====

    // ==== ARTIFACTS TAB ====

    // ==== PERSONAL LORE TAB ====

    // ==== PLAYING CARDS TAB ====

    // ==== PLAYING CARDS (OBSCURED) TAB ====

    // ==== BORROWED TAB ====


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
