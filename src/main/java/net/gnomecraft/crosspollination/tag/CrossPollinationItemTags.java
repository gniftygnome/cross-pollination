package net.gnomecraft.crosspollination.tag;

import net.gnomecraft.crosspollination.CrossPollination;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.Identifier;

public class CrossPollinationItemTags {
    public static final TagKey<Item> COMMON_GRAVEL = CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath("c", "gravel"));

    // Tag of items which, if present, should be treated as generic compostable fishes
    public static final TagKey<Item> MODDED_FISHES = CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, "modded_fishes"));
    // Tag of items which, if present, should be treated as generic compostable vegetation
    public static final TagKey<Item> MODDED_VEG = CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, "modded_veg"));

    // Create mod compatibility 1.20.1 (replaced by stripped_logs and stripped_woods in 1.21)
    public static final TagKey<Item> MODDED_STRIPPED_LOGS = CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath("create", "modded_stripped_logs"));
    public static final TagKey<Item> MODDED_STRIPPED_WOOD = CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath("create", "modded_stripped_wood"));

    public static void init() {
    }

    private static TagKey<Item> of(String path) {
        return CrossPollinationItemTags.of(Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, path));
    }

    private static TagKey<Item> of(Identifier id) {
        return TagKey.create(Registries.ITEM, id);
    }
}
