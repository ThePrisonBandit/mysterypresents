package me.theprisonbandit.mysterypresents.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = "mysterypresents")
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var packOutput = generator.getPackOutput();
        var existingFileHelper = event.getExistingFileHelper();
        var lookupProvider = event.getLookupProvider();

        // --- Other Providers (BlockStates, Recipes, etc.) ---
        generator.addProvider(event.includeClient(), new ModBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new ModLootTableProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new ModBlockTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new ModAdvancementProvider(packOutput, lookupProvider, existingFileHelper));


        // --- MULTI-LANGUAGE GENERATION ---

        // 1. Define the data for all languages
        Map<String, Map<String, String>> languages = new HashMap<>();

        // English (en_us)
        Map<String, String> en_us = new HashMap<>();
        en_us.put("block.mysterypresents.mystery_present", "Mystery Present");
        en_us.put("creativetab.mystery_presents_tab", "Mystery Presents");
        en_us.put("advancement.mysterypresents.the_gift_of_giving.title", "The Gift of Giving!");
        en_us.put("advancement.mysterypresents.the_gift_of_giving.description", "Obtain some wrapping paper to start gifting.");
        en_us.put("advancement.mysterypresents.found_mystery_present.title", "Mystery Unwrapped");
        en_us.put("advancement.mysterypresents.found_mystery_present.description", "Acquire a Mystery Present. Be careful opening it!");
        languages.put("en_us", en_us);

        // German (de_de)
        Map<String, String> de_de = new HashMap<>();
        de_de.put("block.mysterypresents.mystery_present", "Geheimnisvolles Geschenk");
        de_de.put("creativetab.mystery_presents_tab", "Geheimnisvolle Geschenke");
        de_de.put("advancement.mysterypresents.the_gift_of_giving.title", "Die Gabe des Schenkens!");
        de_de.put("advancement.mysterypresents.the_gift_of_giving.description", "Besorge dir etwas Geschenkpapier, um mit dem Schenken zu beginnen.");
        de_de.put("advancement.mysterypresents.found_mystery_present.title", "Geheimnis gelüftet");
        de_de.put("advancement.mysterypresents.found_mystery_present.description", "Erhalte ein geheimnisvolles Geschenk. Sei vorsichtig beim Öffnen!");
        languages.put("de_de", de_de);

        // Russian (ru_ru)
        Map<String, String> ru_ru = new HashMap<>();
        ru_ru.put("block.mysterypresents.mystery_present", "Таинственный подарок");
        ru_ru.put("creativetab.mystery_presents_tab", "Таинственные подарки");
        ru_ru.put("advancement.mysterypresents.the_gift_of_giving.title", "Радость дарения!");
        ru_ru.put("advancement.mysterypresents.the_gift_of_giving.description", "Найдите упаковочную бумагу, чтобы начать дарить подарки.");
        ru_ru.put("advancement.mysterypresents.found_mystery_present.title", "Тайна раскрыта");
        ru_ru.put("advancement.mysterypresents.found_mystery_present.description", "Получите таинственный подарок. Будьте осторожны, открывая его!");
        languages.put("ru_ru", ru_ru);

        // French (fr_fr)
        Map<String, String> fr_fr = new HashMap<>();
        fr_fr.put("block.mysterypresents.mystery_present", "Cadeau Mystère");
        fr_fr.put("creativetab.mystery_presents_tab", "Cadeaux Mystères");
        fr_fr.put("advancement.mysterypresents.the_gift_of_giving.title", "La Joie d'Offrir !");
        fr_fr.put("advancement.mysterypresents.the_gift_of_giving.description", "Obtenez du papier cadeau pour commencer à offrir.");
        fr_fr.put("advancement.mysterypresents.found_mystery_present.title", "Mystère Déballé");
        fr_fr.put("advancement.mysterypresents.found_mystery_present.description", "Obtenez un cadeau mystère. Attention en l'ouvrant !");
        languages.put("fr_fr", fr_fr);

        // Spanish (es_es)
        Map<String, String> es_es = new HashMap<>();
        es_es.put("block.mysterypresents.mystery_present", "Regalo Misterioso");
        es_es.put("creativetab.mystery_presents_tab", "Regalos Misteriosos");
        es_es.put("advancement.mysterypresents.the_gift_of_giving.title", "¡El Don de Dar!");
        es_es.put("advancement.mysterypresents.the_gift_of_giving.description", "Consigue papel de regalo para empezar a regalar.");
        es_es.put("advancement.mysterypresents.found_mystery_present.title", "Misterio Desvelado");
        es_es.put("advancement.mysterypresents.found_mystery_present.description", "Consigue un regalo misterioso. ¡Ten cuidado al abrirlo!");
        languages.put("es_es", es_es);

        // Dutch (nl_nl)
        Map<String, String> nl_nl = new HashMap<>();
        nl_nl.put("block.mysterypresents.mystery_present", "Mysterieus Cadeau");
        nl_nl.put("creativetab.mystery_presents_tab", "Mysterieuze Cadeaus");
        nl_nl.put("advancement.mysterypresents.the_gift_of_giving.title", "Het Geschenk van Geven!");
        nl_nl.put("advancement.mysterypresents.the_gift_of_giving.description", "Verkrijg wat inpakpapier om te beginnen met geven.");
        nl_nl.put("advancement.mysterypresents.found_mystery_present.title", "Mysterie Ontrafeld");
        nl_nl.put("advancement.mysterypresents.found_mystery_present.description", "Verkrijg een mysterieus cadeau. Wees voorzichtig met openen!");
        languages.put("nl_nl", nl_nl);

        // 2. Loop through and register a provider for each language
        for (Map.Entry<String, Map<String, String>> entry : languages.entrySet()) {
            String locale = entry.getKey();
            Map<String, String> translationData = entry.getValue();

            generator.addProvider(
                    event.includeClient(),
                    new ModLangProvider(packOutput, "mysterypresents", locale, translationData)
            );
        }
    }
}
