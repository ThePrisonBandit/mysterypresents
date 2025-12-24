package me.theprisonbandit.mysterypresents.datagen;
import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, "mysterypresents", existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // Replicates axe.json
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.MYSTERY_PRESENT.get());
    }
}