package net.silentchaos512.berries.data;

import java.util.concurrent.CompletableFuture;

import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.minecraft.data.PackOutput;
import net.silentchaos512.berries.BerriesMod;
import net.silentchaos512.berries.setup.BamConst;

import java.util.List;
import java.util.Optional;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void start() {
        var biomeHolderGetter = this.registries.lookupOrThrow(Registries.BIOME);

        add(
                "barley_seeds_from_grass",
                new AddTableLootModifier(
                        Optional.of(Holder.direct(
                                AllOfCondition.allOf(
                                        AnyOfCondition.anyOf(
                                                LootTableIdCondition.builder(Identifier.withDefaultNamespace("blocks/short_grass")),
                                                LootTableIdCondition.builder(Identifier.withDefaultNamespace("blocks/tall_grass"))
                                        ),
                                        LocationCheck.checkLocation(
                                                LocationPredicate.Builder.location()
                                                        .setBiomes(
                                                                HolderSet.direct(
                                                                        biomeHolderGetter.getOrThrow(Biomes.BIRCH_FOREST),
                                                                        biomeHolderGetter.getOrThrow(Biomes.FLOWER_FOREST),
                                                                        biomeHolderGetter.getOrThrow(Biomes.FOREST),
                                                                        biomeHolderGetter.getOrThrow(Biomes.GROVE),
                                                                        biomeHolderGetter.getOrThrow(Biomes.MEADOW),
                                                                        biomeHolderGetter.getOrThrow(Biomes.PLAINS),
                                                                        biomeHolderGetter.getOrThrow(Biomes.WINDSWEPT_FOREST),
                                                                        biomeHolderGetter.getOrThrow(Biomes.WINDSWEPT_HILLS)
                                                                )
                                                        )
                                        )
                                ).build()
                        )),
                        IGlobalLootModifier.DEFAULT_PRIORITY,
                        BamConst.LOOT_TABLE_BARLEY_SEEDS
                ),
                List.of()
        );
    }
}
