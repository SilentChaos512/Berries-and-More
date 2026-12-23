package net.silentchaos512.berries.data;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.minecraft.data.PackOutput;
import net.silentchaos512.berries.setup.BamBlocks;
import net.silentchaos512.berries.setup.BamTags;

class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BamTags.Blocks.STORAGE_BLOCKS_BARLEY).add(BamBlocks.BARLEY_BLOCK.key());
    }
}
