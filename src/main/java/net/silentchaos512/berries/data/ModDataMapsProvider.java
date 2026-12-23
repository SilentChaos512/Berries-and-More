package net.silentchaos512.berries.data;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.VillagerCompostable;
import net.silentchaos512.berries.setup.BamTags;

public class ModDataMapsProvider extends DataMapProvider {
    public ModDataMapsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        // Compostable chances are item components as of 26.3 (see BamItems)
        final var villagerCompostables = builder(NeoForgeDataMaps.VILLAGER_COMPOSTABLES);
        villagerCompostables.add(BamTags.Items.SEEDS_BARLEY, new VillagerCompostable(true), false);
        villagerCompostables.build();
    }
}
