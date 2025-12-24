package me.theprisonbandit.mysterypresents.datagen;

import me.theprisonbandit.mysterypresents.client.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, "mysterypresents", existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // This generates your "mystery_present.json" (item model)
        // It says: "My parent is the block model 'mysterypresents:block/mystery_present'"
        withExistingParent(ModBlocks.MYSTERY_PRESENT.getId().getPath(), modLoc("block/mystery_present"));
    }
}