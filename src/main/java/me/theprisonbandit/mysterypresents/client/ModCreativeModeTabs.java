package me.theprisonbandit.mysterypresents.client;

import me.theprisonbandit.mysterypresents.Mysterypresents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Mysterypresents.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MYSTERY_PRESENTS_TAB =
            CREATIVE_MODE_TABS.register("mystery_presents_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.mystery_presents_tab"))
                    .icon(() -> new ItemStack(ModBlocks.MYSTERY_PRESENT.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.MYSTERY_PRESENT.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
