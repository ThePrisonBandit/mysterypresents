package me.theprisonbandit.mysterypresents.datagen;
import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import net.minecraft.core.HolderLookup;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK)
        ), lookupProvider);
    }

    // Inner class for the actual block drops
    public static class ModBlockLoot extends BlockLootSubProvider {
        protected ModBlockLoot(HolderLookup.Provider provider) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
        }

        @Override
        protected void generate() {
            // Replicates "survives_explosion" and dropping the item itself
            this.dropSelf(ModBlocks.MYSTERY_PRESENT.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            // Tell the generator which blocks belong to us
            return Collections.singletonList(ModBlocks.MYSTERY_PRESENT.get());
        }
    }
}