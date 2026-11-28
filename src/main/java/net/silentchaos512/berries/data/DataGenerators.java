package net.silentchaos512.berries.data;

import net.minecraft.data.DataGenerator;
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
        DataGenerator gen = event.getGenerator();
        var packOutput = event.getGenerator().getPackOutput();
        var lookupProvider = event.getWorldLookupProvider();

        gen.addProvider(true, new ModModelProvider(packOutput));
        gen.addProvider(true, new ModLanguageProvider(event.getGenerator()));

        gen.addProvider(true, new ModGlobalLootModifierProvider(event));

        var blockTagsUnused = new ModBlockTagsProvider(event);
        gen.addProvider(true, blockTagsUnused);
        gen.addProvider(true, new ModItemTagProvider(packOutput, lookupProvider, blockTagsUnused));

        gen.addProvider(true, WorldGenGenerator.create(event));

        gen.addProvider(true, new ModDataMapsProvider(event));
    }

    /**
     * Recipes, loot tables, and advancements became reloadable datapack registries in 26.3, so they are generated from
     * registry bootstraps instead of standalone data providers.
     */
    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new);
        ModLootTables.gather(event);
    }
}
