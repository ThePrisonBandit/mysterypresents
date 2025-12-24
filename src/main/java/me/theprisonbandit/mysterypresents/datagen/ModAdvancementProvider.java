package me.theprisonbandit.mysterypresents.datagen;

import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends AdvancementProvider {
    public ModAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, existingFileHelper, List.of(new ModAdvancements()));
    }

    public static class ModAdvancements implements AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {

            // 1. The Gift of Giving
            AdvancementHolder rootAdvancement = Advancement.Builder.advancement()
                    .display(
                            Items.PAPER,
                            Component.translatable("advancement.mysterypresents.the_gift_of_giving.title"),
                            Component.translatable("advancement.mysterypresents.the_gift_of_giving.description"),
                            // FIX: Use static method instead of 'new ResourceLocation'
                            ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/advancements/backgrounds/stone.png"),
                            AdvancementType.TASK,
                            true, true, false
                    )
                    .addCriterion("has_paper", InventoryChangeTrigger.TriggerInstance.hasItems(Items.PAPER))
                    .save(consumer, "mysterypresents:the_gift_of_giving");

            // 2. Mystery Unwrapped (Child of above)
            Advancement.Builder.advancement()
                    .parent(rootAdvancement)
                    .display(
                            ModBlocks.MYSTERY_PRESENT.get(),
                            Component.translatable("advancement.mysterypresents.found_mystery_present.title"),
                            Component.translatable("advancement.mysterypresents.found_mystery_present.description"),
                            null, // No background needed for children
                            AdvancementType.GOAL,
                            true, true, false
                    )
                    .addCriterion("has_mystery_present", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.MYSTERY_PRESENT.get()))
                    .save(consumer, "mysterypresents:found_mystery_present");
        }
    }
}