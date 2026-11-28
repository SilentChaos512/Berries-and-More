package net.silentchaos512.berries.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider.SubProviderEntry;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import net.silentchaos512.berries.setup.BamConst;
import net.silentchaos512.berries.setup.BamItems;

/**
 * Loot tables are a reloadable datapack registry as of 26.3, so they are gathered in
 * {@link net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent} instead of being a standalone provider.
 */
public final class ModLootTables {
    private ModLootTables() {}

    public static DatapackRegistryGatherer gather(DatapackRegistryGatherer gatherer) {
        return gatherer.lootTable(
                new SubProviderEntry(ModBlockLootProvider::new, LootContextParamSets.BLOCK),
                new SubProviderEntry(ModLootTables::barleySeeds, LootContextParamSets.BLOCK)
        );
    }

    private static LootTableSubProvider barleySeeds(LootTableSubProvider.Context output) {
        return () -> {
            var enchantments = output.lookup(Registries.ENCHANTMENT);
            output.accept(
                    BamConst.LOOT_TABLE_BARLEY_SEEDS,
                    LootTable.lootTable()
                            .withPool(
                                    LootPool.lootPool()
                                            .setRolls(ContextIntProviders.exactly(1))
                                            .add(
                                                    LootItem.lootTableItem(BamItems.BARLEY_SEEDS)
                                                            .when(LootItemRandomChanceCondition.randomChance(0.0625f))
                                                            .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE), 2))
                                            )
                            )
            );
        };
    }
}
