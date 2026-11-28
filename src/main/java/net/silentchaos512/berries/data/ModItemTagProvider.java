package net.silentchaos512.berries.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.silentchaos512.berries.BerriesMod;
import net.silentchaos512.berries.setup.BamBlocks;
import net.silentchaos512.berries.setup.BamItems;
import net.silentchaos512.berries.setup.BamTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider blocks) {
        super(packOutput, lookupProvider, BerriesMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BamTags.Items.STORAGE_BLOCKS_BARLEY).add(ResourceKey.create(Registries.ITEM, BamBlocks.BARLEY_BLOCK.getId()));

        tag(BamTags.Items.BERRIES).add(
                BamItems.ACEROLA_BERRIES.key(),
                BamItems.SEABERRIES.key(),
                BamItems.SNOWBERRIES.key(),
                BamItems.VOID_BERRIES.key(),
                BamItems.SCORCH_BERRIES.key()
        );
        tag(Tags.Items.FOODS_BERRY).addTag(BamTags.Items.BERRIES);

        tag(BamTags.Items.JUICES).add(
                BamItems.ACEROLA_BERRY_JUICE.key(),
                BamItems.SEABERRY_JUICE.key(),
                BamItems.SNOWBERRY_JUICE.key(),
                BamItems.VOID_BERRY_JUICE.key(),
                BamItems.SCORCH_BERRY_JUICE.key(),
                BamItems.SWEET_BERRY_JUICE.key(),
                BamItems.GLOW_BERRY_JUICE.key()
        );
        tag(BamTags.Items.FOODS_JUICE).addTag(BamTags.Items.JUICES);

        tag(BamTags.Items.PIES).add(
                BamItems.ACEROLA_BERRY_PIE.key(),
                BamItems.SEABERRY_PIE.key(),
                BamItems.SNOWBERRY_PIE.key(),
                BamItems.VOID_BERRY_PIE.key(),
                BamItems.SCORCH_BERRY_PIE.key(),
                BamItems.SWEET_BERRY_PIE.key(),
                BamItems.GLOW_BERRY_PIE.key()
        );
        tag(BamTags.Items.FOODS_PIE).addTag(BamTags.Items.PIES);

        tag(BamTags.Items.TEAS).add(
                BamItems.ACEROLA_BERRY_TEA.key(),
                BamItems.SEABERRY_TEA.key(),
                BamItems.SNOWBERRY_TEA.key(),
                BamItems.VOID_BERRY_TEA.key(),
                BamItems.SCORCH_BERRY_TEA.key(),
                BamItems.SWEET_BERRY_TEA.key(),
                BamItems.GLOW_BERRY_TEA.key()
        );
        tag(BamTags.Items.FOODS_TEA).addTag(BamTags.Items.TEAS);

        tag(BamTags.Items.WINES).add(
                BamItems.ACEROLA_BERRY_WINE.key(),
                BamItems.SEABERRY_WINE.key(),
                BamItems.SNOWBERRY_WINE.key(),
                BamItems.VOID_BERRY_WINE.key(),
                BamItems.SCORCH_BERRY_WINE.key(),
                BamItems.SWEET_BERRY_WINE.key(),
                BamItems.GLOW_BERRY_WINE.key()
        );
        tag(BamTags.Items.FOODS_WINE).addTag(BamTags.Items.WINES);

        tag(Tags.Items.FOODS_BREAD).add(BamItems.BARLEY_BREAD.key());

        tag(Tags.Items.FOODS)
                .addTag(BamTags.Items.FOODS_JUICE)
                .addTag(BamTags.Items.FOODS_PIE)
                .addTag(BamTags.Items.FOODS_TEA)
                .addTag(BamTags.Items.FOODS_WINE)
                .add(BamItems.CHOCOLATE_BAR.key())
                .add(BamItems.CHOCOLATE_MILK.key())
                .add(BamItems.HOT_COCOA.key())
                .add(BamItems.ORZO.key());

        var barley = BamItems.BARLEY.key();
        tag(BamTags.Items.CROPS_BARLEY).add(barley);
        tag(Tags.Items.CROPS).addTag(BamTags.Items.CROPS_BARLEY);
        tag(ItemTags.COW_FOOD).add(barley);
        tag(ItemTags.GOAT_FOOD).add(barley);
        tag(ItemTags.HORSE_FOOD).add(barley);
        tag(ItemTags.LLAMA_FOOD).add(barley);
        tag(ItemTags.SHEEP_FOOD).add(barley);

        tag(ItemTags.LLAMA_TEMPT_ITEMS).add(ResourceKey.create(Registries.ITEM, BamBlocks.BARLEY_BLOCK.getId()));

        var barleySeeds = BamItems.BARLEY_SEEDS.key();
        tag(BamTags.Items.SEEDS_BARLEY).add(barleySeeds);
        tag(Tags.Items.SEEDS).addTag(BamTags.Items.SEEDS_BARLEY);
        tag(ItemTags.CHICKEN_FOOD).add(barleySeeds);
        tag(ItemTags.PARROT_FOOD).add(barleySeeds);
        tag(ItemTags.PARROT_POISONOUS_FOOD).add(BamItems.CHOCOLATE_BAR.key());
        tag(ItemTags.VILLAGER_PLANTABLE_SEEDS).add(barleySeeds);
    }
}
