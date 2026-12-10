package net.gnomecraft.crosspollination.composter;

import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.gnomecraft.crosspollination.CrossPollination;
import net.gnomecraft.crosspollination.config.CrossPollinationConfig;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.item.Items;
import net.minecraft.core.registries.BuiltInRegistries;

public class CrossPollinationCompostMoreItems {
    private static boolean modsRegistered = false;

    public static void init() {
        CrossPollinationConfig config = CrossPollination.getConfig();

        // Allow composting bamboo (slowly).
        if (config.compostBamboo) {
            ComposterBlock.add(0.05f, Items.BAMBOO);
        }

        // Fish make great compost...
        if (config.compostFish) {
            ComposterBlock.add(0.50f, Items.TROPICAL_FISH);
            ComposterBlock.add(0.65f, Items.COD);
            ComposterBlock.add(0.65f, Items.COOKED_COD);
            ComposterBlock.add(0.85f, Items.SALMON);
            ComposterBlock.add(0.85f, Items.COOKED_SALMON);
        }

        // Leather is compostable given time.
        if (config.compostLeather) {
            ComposterBlock.add(0.05f, Items.LEATHER);
            ComposterBlock.add(0.35f, Items.LEATHER_HORSE_ARMOR);
            ComposterBlock.add(0.25f, Items.LEATHER_HELMET);
            ComposterBlock.add(0.40f, Items.LEATHER_CHESTPLATE);
            ComposterBlock.add(0.35f, Items.LEATHER_LEGGINGS);
            ComposterBlock.add(0.20f, Items.LEATHER_BOOTS);
            ComposterBlock.add(0.15f, Items.SADDLE);
        }

        // Silly Mojang, potatoes are potatoes.
        if (config.compostPotatoes) {
            ComposterBlock.add(0.65f, Items.POISONOUS_POTATO);
        }

        // Shoe-horn this in when tags become available ... ick.
        CommonLifecycleEvents.TAGS_LOADED.register((registryManager, client) -> {
            if (!modsRegistered) {
                modsRegistered = true;
                BuiltInRegistries.ITEM.forEach(item -> {
                    // Add modded fishes
                    if (config.compostFish) {
                        if (item.getDefaultInstance().is(CrossPollinationItemTags.MODDED_FISHES)) {
                            ComposterBlock.add(0.50f, item);
                        }
                    }

                    // Add modded generic vegetation
                    if (item.getDefaultInstance().is(CrossPollinationItemTags.MODDED_VEG)) {
                        ComposterBlock.add(0.30f, item);
                    }
                });
            }
        });
    }
}
