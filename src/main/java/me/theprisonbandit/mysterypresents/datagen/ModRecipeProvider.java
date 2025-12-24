package me.theprisonbandit.mysterypresents.datagen;
import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.MYSTERY_PRESENT.get())
                .pattern("GPR")
                .pattern("PCP")
                .pattern("RPG")
                .define('P', Items.PAPER)
                .define('C', Items.CHEST)
                .define('G', Items.GREEN_DYE)
                .define('R', Items.RED_DYE)
                .unlockedBy("has_paper", has(Items.PAPER))
                .save(output);
    }
}