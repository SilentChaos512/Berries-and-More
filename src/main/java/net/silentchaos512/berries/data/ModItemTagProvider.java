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
                BamItems.ACEROLA_BERRIES.getKey(),
                BamItems.SEABERRIES.getKey(),
                BamItems.SNOWBERRIES.getKey(),
                BamItems.VOID_BERRIES.getKey(),
                BamItems.SCORCH_BERRIES.getKey()
        );
        tag(Tags.Items.FOODS_BERRY).addTag(BamTags.Items.BERRIES);

        tag(BamTags.Items.JUICES).add(
                BamItems.ACEROLA_BERRY_JUICE.getKey(),
                BamItems.SEABERRY_JUICE.getKey(),
                BamItems.SNOWBERRY_JUICE.getKey(),
                BamItems.VOID_BERRY_JUICE.getKey(),
                BamItems.SCORCH_BERRY_JUICE.getKey(),
                BamItems.SWEET_BERRY_JUICE.getKey(),
                BamItems.GLOW_BERRY_JUICE.getKey()
        );
        tag(BamTags.Items.FOODS_JUICE).addTag(BamTags.Items.JUICES);

        tag(BamTags.Items.PIES).add(
                BamItems.ACEROLA_BERRY_PIE.getKey(),
                BamItems.SEABERRY_PIE.getKey(),
                BamItems.SNOWBERRY_PIE.getKey(),
                BamItems.VOID_BERRY_PIE.getKey(),
                BamItems.SCORCH_BERRY_PIE.getKey(),
                BamItems.SWEET_BERRY_PIE.getKey(),
                BamItems.GLOW_BERRY_PIE.getKey()
        );
        tag(BamTags.Items.FOODS_PIE).addTag(BamTags.Items.PIES);

        tag(BamTags.Items.TEAS).add(
                BamItems.ACEROLA_BERRY_TEA.getKey(),
                BamItems.SEABERRY_TEA.getKey(),
                BamItems.SNOWBERRY_TEA.getKey(),
                BamItems.VOID_BERRY_TEA.getKey(),
                BamItems.SCORCH_BERRY_TEA.getKey(),
                BamItems.SWEET_BERRY_TEA.getKey(),
                BamItems.GLOW_BERRY_TEA.getKey()
        );
        tag(BamTags.Items.FOODS_TEA).addTag(BamTags.Items.TEAS);

        tag(BamTags.Items.WINES).add(
                BamItems.ACEROLA_BERRY_WINE.getKey(),
                BamItems.SEABERRY_WINE.getKey(),
                BamItems.SNOWBERRY_WINE.getKey(),
                BamItems.VOID_BERRY_WINE.getKey(),
                BamItems.SCORCH_BERRY_WINE.getKey(),
                BamItems.SWEET_BERRY_WINE.getKey(),
                BamItems.GLOW_BERRY_WINE.getKey()
        );
        tag(BamTags.Items.FOODS_WINE).addTag(BamTags.Items.WINES);

        tag(Tags.Items.FOODS_BREAD).add(BamItems.BARLEY_BREAD.getKey());

        tag(Tags.Items.FOODS)
                .addTag(BamTags.Items.FOODS_JUICE)
                .addTag(BamTags.Items.FOODS_PIE)
                .addTag(BamTags.Items.FOODS_TEA)
                .addTag(BamTags.Items.FOODS_WINE)
                .add(BamItems.CHOCOLATE_BAR.getKey())
                .add(BamItems.CHOCOLATE_MILK.getKey())
                .add(BamItems.HOT_COCOA.getKey())
                .add(BamItems.ORZO.getKey());

        var barley = BamItems.BARLEY.getKey();
        tag(BamTags.Items.CROPS_BARLEY).add(barley);
        tag(Tags.Items.CROPS).addTag(BamTags.Items.CROPS_BARLEY);
        tag(ItemTags.COW_FOOD).add(barley);
        tag(ItemTags.GOAT_FOOD).add(barley);
        tag(ItemTags.HORSE_FOOD).add(barley);
        tag(ItemTags.LLAMA_FOOD).add(barley);
        tag(ItemTags.SHEEP_FOOD).add(barley);

        tag(ItemTags.LLAMA_TEMPT_ITEMS).add(ResourceKey.create(Registries.ITEM, BamBlocks.BARLEY_BLOCK.getId()));

        var barleySeeds = BamItems.BARLEY_SEEDS.getKey();
        tag(BamTags.Items.SEEDS_BARLEY).add(barleySeeds);
        tag(Tags.Items.SEEDS).addTag(BamTags.Items.SEEDS_BARLEY);
        tag(ItemTags.CHICKEN_FOOD).add(barleySeeds);
        tag(ItemTags.PARROT_FOOD).add(barleySeeds);
        tag(ItemTags.PARROT_POISONOUS_FOOD).add(BamItems.CHOCOLATE_BAR.getKey());
        tag(ItemTags.VILLAGER_PLANTABLE_SEEDS).add(barleySeeds);
    }
}
