package me.theprisonbandit.mysterypresents.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import java.util.Map;

public class ModLangProvider extends LanguageProvider {
    private final Map<String, String> translations;

    public ModLangProvider(PackOutput output, String modid, String locale, Map<String, String> translations) {
        super(output, modid, locale);
        this.translations = translations;
    }

    @Override
    protected void addTranslations() {
        // Automatically adds every entry from the map to the language file
        translations.forEach(this::add);
    }
}