package me.theprisonbandit.mysterypresents.client;

import me.theprisonbandit.mysterypresents.Mysterypresents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Mysterypresents.MODID);

    public static final DeferredItem<BlockItem> MYSTERY_PRESENT_ITEM = ITEMS.register("mystery_present",
            () -> new BlockItem(ModBlocks.MYSTERY_PRESENT.get(), new BlockItem.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
