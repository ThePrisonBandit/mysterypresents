package me.theprisonbandit.mysterypresents.client;

import me.theprisonbandit.mysterypresents.Mysterypresents;
import me.theprisonbandit.mysterypresents.blocks.MysteryPresentBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Mysterypresents.MODID);

    public static final DeferredBlock<Block> MYSTERY_PRESENT = BLOCKS.register("mystery_present",
            () -> new MysteryPresentBlock(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}