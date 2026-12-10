package net.gnomecraft.crosspollination.tag;

import net.gnomecraft.crosspollination.CrossPollination;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.Identifier;

public final class CrossPollinationBlockTags {
	public static final TagKey<Block> COMMON_BASALTS = CrossPollinationBlockTags.of(Identifier.fromNamespaceAndPath("c", "basalts"));

	public static void init() {
	}

	private static TagKey<Block> of(String path) {
		return CrossPollinationBlockTags.of(Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, path));
	}

	private static TagKey<Block> of(Identifier id) {
		return TagKey.create(Registries.BLOCK, id);
	}
}
