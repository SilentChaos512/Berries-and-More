package net.silentchaos512.berries.data;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.silentchaos512.berries.data.client.ModLanguageProvider;
import net.silentchaos512.berries.data.client.ModModelProvider;

@EventBusSubscriber
public final class DataGenerators {
    private DataGenerators() {}

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModLanguageProvider::new);

        event.addProvider(ModGlobalLootModifierProvider::new);

        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagProvider::new);

        event.addProvider(ModDataMapsProvider::new);
    }

    /**
     * Recipes, loot tables, advancements (26.3) and world generation entries (26.4) are generated from registry
     * bootstraps instead of standalone data providers.
     */
    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new);
        ModLootTables.gather(event);
        WorldGenGenerator.gather(event);
    }
}
