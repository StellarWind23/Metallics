package com.github.stellarwind23.metallics.init;

import com.github.stellarwind23.metallics.content.MetallicsBlocks;
import com.github.stellarwind23.metallics.content.MetallicsItems;
import com.github.stellarwind23.metallics.content.MetallicsRecipes;
import com.github.stellarwind23.metallics.content.MetallicsTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Metallics {

    public static final String MOD_ID = "metallics";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {

        LOGGER.info("Initializing common code...");

        MetallicsTabs.init();
        MetallicsBlocks.init();
        MetallicsItems.init();
        MetallicsRecipes.init();

        LOGGER.info("Metallics tabs/blocks/blockEntities/items registered!");
    }
}
