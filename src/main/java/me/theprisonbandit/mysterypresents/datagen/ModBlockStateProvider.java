package me.theprisonbandit.mysterypresents.datagen;

import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, "mysterypresents", exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        Block block = ModBlocks.MYSTERY_PRESENT.get();

        // 1. Create the Block Model (replicating "mystery_present (1).json")
        // uses "minecraft:block/cube_bottom_top" logic automatically
        ModelFile mysteryBlockModel = models().cubeBottomTop(
                "mystery_present",                // Name of the model file
                modLoc("block/mystery_present_side"),   // Side texture
                modLoc("block/mystery_present_bottom"), // Bottom texture
                modLoc("block/mystery_present_top")     // Top texture
        );

        // 2. Create the Block State pointing to that model
        simpleBlock(block, mysteryBlockModel);
    }
}