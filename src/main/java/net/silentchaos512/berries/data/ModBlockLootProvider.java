package net.silentchaos512.berries.data;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.silentchaos512.berries.setup.BamBlocks;
import net.silentchaos512.berries.setup.BamItems;

import java.util.Collections;
import java.util.stream.Collectors;

public class ModBlockLootProvider extends BlockLootSubProvider {
    protected ModBlockLootProvider(LootTableSubProvider.Context output) {
        super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BamBlocks.REGISTER.getEntries().stream()
                .map(DeferredHolder::get)
                .collect(Collectors.toSet());
    }

    @Override
    protected void generate() {
        berryBush(BamBlocks.ACEROLA_BERRY_BUSH.get(), BamItems.ACEROLA_BERRIES.get());
        berryBush(BamBlocks.SEABERRY_BUSH.get(), BamItems.SEABERRIES.get());
        berryBush(BamBlocks.SNOWBERRY_BUSH.get(), BamItems.SNOWBERRIES.get());
        berryBush(BamBlocks.SCORCH_BERRY_BUSH.get(), BamItems.SCORCH_BERRIES.get());
        berryBush(BamBlocks.VOID_BERRY_BUSH.get(), BamItems.VOID_BERRIES.get());

        dropSelf(BamBlocks.BARLEY_BLOCK.get());

        add(
                BamBlocks.BARLEY.get(),
                createCropDrops(
                        BamBlocks.BARLEY_BLOCK.get(),
                        BamItems.BARLEY.get(),
                        BamItems.BARLEY_SEEDS.get(),
                        MatchBlock.blockMatches(
                                this.blocks,
                                BamBlocks.BARLEY.get(),
                                StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7)
                        )
                )
        );
    }

    private void berryBush(Block bush, Item berries) {
        add(
                bush,
                block -> this.applyExplosionDecay(
                        block,
                        LootTable.lootTable()
                                .withPool(
                                        LootPool.lootPool()
                                                .when(
                                                        MatchBlock.blockMatches(
                                                                this.blocks,
                                                                bush,
                                                                StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 3)
                                                        )
                                                )
                                                .add(LootItem.lootTableItem(berries))
                                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 3)))
                                                .apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                                .withPool(
                                        LootPool.lootPool()
                                                .when(
                                                        MatchBlock.blockMatches(
                                                                this.blocks,
                                                                bush,
                                                                StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 2)
                                                        )
                                                )
                                                .add(LootItem.lootTableItem(berries))
                                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2)))
                                                .apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                )
        );
    }
}
