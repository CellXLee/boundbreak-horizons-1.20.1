package net.elsewhere.horizons.item;

import net.elsewhere.horizons.Horizons;
import net.elsewhere.horizons.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Horizons.MOD_ID);

    // TESTaroOnies
// TESTAROONNIIIESSS but double


    // ==== NOTES BEFORE USING ====
    // Please read the tab descriptions! As they'll help you stay organized.
    // Please keep dissimilar categories spaced from each other!
    // This means items and blocks should have some kind of clear signifier of them being broken up.
    // Generally, just see what's already there as a guide! Things can generally be moved around after if needed.


    // ==== HORIZONS TAB ====
    //
    // Contains basically anything in the mod.
    //
    // If it doesn't seem to fit in any one of the other categories, place it here!
    // It's just a generalized tab, and is A-OK to be a bit messy. Just categorize them as you can for easy access.
    // I'd like to generally keep things within the categories placed with notes
    // But these are not hard parameters.
    public static final RegistryObject<CreativeModeTab> HORIZONS_TAB = CREATIVE_MODE_TABS.register("horizons_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .title(Component.translatable("creativetab.horizons_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        // Icons
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());
                        pOutput.accept(ModItems.DOWN_ICON.get());
                        pOutput.accept(ModItems.UP_ICON.get());
                        pOutput.accept(ModItems.PERDU_ICON.get());
                        pOutput.accept(ModItems.ROBOT_ICON.get());
                        // Tools

                        // Items
                        pOutput.accept(ModItems.EASTER_EGG.get());
                        // Blocks


                    }).build());

    // ==== MEDICAL TAB ====
    //
    // Contains any medical items or things that include blood, gore, bones, or other anatomical assets.
    //
    // Mostly, things are kept in this tab as to not jumpscare players with gore.
    // Also includes things like bandages, surgical equipment, syringes, medicines, etc. for the mod.
    // Please keep like items grouped (like put blood next to blood, bones next to bones, tools next to tools, etc.)
    public static final RegistryObject<CreativeModeTab> HORIZONS_MEDICAL_TAB = CREATIVE_MODE_TABS.register("horizons_medical_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_medical_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== WORLD LORE TAB ====
    //
    // Contains all world lore items for the server.
    //
    // Basically anything that delves into the world of Ekrania-10 or its inhabitants of the past.
    // Can include old NPC's possessions, current NPC's possessions, etc.
    public static final RegistryObject<CreativeModeTab> HORIZONS_WORLD_TAB = CREATIVE_MODE_TABS.register("horizons_world_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_MEDICAL_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_world_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== ARTIFACTS TAB ====
    //
    // Contains all artifacts within the server.
    //
    // They are similar to world lore items, however artifacts generally serve some kind of purpose or perform a function.
    public static final RegistryObject<CreativeModeTab> HORIZONS_ARTIFACTS_TAB = CREATIVE_MODE_TABS.register("horizons_artifacts_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_WORLD_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_artifacts_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== PERSONAL LORE TAB ====
    //
    // Contains all personal lore items for the players.
    public static final RegistryObject<CreativeModeTab> HORIZONS_PERSONAL_TAB = CREATIVE_MODE_TABS.register("horizons_personal_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_ARTIFACTS_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_personal_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== PLAYING CARDS TAB ====
    //
    // Contains all playing cards.
    //
    // Each has a unique design and is labeled properly.
    //
    // All cards MUST be kept in the order detailed below
    //     SPADES (1 -> king) -> HEARTS (1 -> king) -> CLUBS (1 -> king) -> DIAMONDS (1 -> king)
    //     Followed by the red joker (1337) and black joker (80085)
    public static final RegistryObject<CreativeModeTab> HORIZONS_PLAYING_CARDS_TAB = CREATIVE_MODE_TABS.register("horizons_playing_cards_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_PERSONAL_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_playing_cards_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== PLAYING CARDS (OBSCURED) TAB ====
    //
    // Contains all playing cards in a way that they are not facing the player.
    //
    // They lack any real way to tell which card is which (though tooltips will give a hint)
    //
    // All cards MUST be kept in the order detailed below
    //     SPADES (1 -> king) -> HEARTS (1 -> king) -> CLUBS (1 -> king) -> DIAMONDS (1 -> king)
    //     Followed by the red joker (1337) and black joker (80085)
    public static final RegistryObject<CreativeModeTab> HORIZONS_PLAYING_CARDS_OBSCURED_TAB = CREATIVE_MODE_TABS.register("horizons_playing_cards_obscured_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_PLAYING_CARDS_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_playing_cards_obscured_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        // Nothing here yet! Have some filler code while you're here ^3^
                        pOutput.accept(ModItems.BOUNDBREAK_ICON.get());

                    }).build());

    // ==== BORROWED ASSETS TAB ====
    //
    // Contains all assets borrowed from other mods.
    //
    // The hope is for these assets to have credits as available and be grouped together as best as possible, but we're not perfect :(
    public static final RegistryObject<CreativeModeTab> HORIZONS_BORROWED_TAB = CREATIVE_MODE_TABS.register("horizons_borrowed_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BOUNDBREAK_ICON.get()))
                    .withTabsBefore(HORIZONS_PLAYING_CARDS_OBSCURED_TAB.getId())
                    .title(Component.translatable("creativetab.horizons_borrowed_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModBlocks.AZURE_JADESTONE.get());

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
