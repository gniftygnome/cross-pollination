package net.gnomecraft.crosspollination.data;

import com.terraformersmc.cinderscapes.Cinderscapes;
import com.terraformersmc.cinderscapes.init.CinderscapesItems;
import com.terraformersmc.terrestria.Terrestria;
import com.terraformersmc.terrestria.init.TerrestriaItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.DefaultResourceConditions;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import net.gnomecraft.basaltcrusher.BasaltCrusher;
import net.gnomecraft.crosspollination.CrossPollination;
import net.gnomecraft.crosspollination.fabricresourcecondition.CrossPollinationResourceConditions;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

import java.util.Collections;
import java.util.function.Consumer;

public class CrossPollinationRecipeProvider extends FabricRecipeProvider {
    protected CrossPollinationRecipeProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    // Convenience additions
    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        new ShapedRecipeJsonBuilder(RecipeCategory.BUILDING_BLOCKS, Items.GILDED_BLACKSTONE, 1)
                .group("decoration")
                .pattern("ggg")
                .pattern("gbg")
                .pattern("ggg")
                .input('b', Items.BLACKSTONE)
                .input('g', Items.GOLD_NUGGET)
                .criterion("has_blackstone", InventoryChangedCriterion.Conditions.items(Items.BLACKSTONE))
                .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableGildedBlackstone")));

        new ShapelessRecipeJsonBuilder(RecipeCategory.BUILDING_BLOCKS, Items.GRASS_BLOCK, 1)
                .group("dirt")
                .input(Items.DIRT)
                .input(Items.WHEAT_SEEDS)
                .criterion("has_seeds", InventoryChangedCriterion.Conditions.items(Items.WHEAT_SEEDS))
                .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("dirtToGrassBlock")));

        new ShapelessRecipeJsonBuilder(RecipeCategory.BUILDING_BLOCKS, Items.MOSS_BLOCK, 2)
                .group("moss")
                .input(Items.BONE_MEAL)
                .input(Items.MOSS_CARPET)
                .input(Items.MOSS_CARPET)
                .input(Items.MOSS_CARPET)
                .criterion("has_moss", InventoryChangedCriterion.Conditions.items(Items.MOSS_CARPET))
                .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("mossCarpetToBlocks")));

        new ShapedRecipeJsonBuilder(RecipeCategory.TRANSPORTATION, Items.SADDLE, 1)
                .group("saddle")
                .pattern("lll")
                .pattern("s s")
                .pattern("i i")
                .input('l', Items.LEATHER)
                .input('s', Items.STRING)
                .input('i', Items.IRON_INGOT)
                .criterion("has_leather", InventoryChangedCriterion.Conditions.items(Items.LEATHER))
                .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableSaddle")));

        offerSmelting(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("snowToWater")),
                Collections.singletonList(Items.POWDER_SNOW_BUCKET),
                RecipeCategory.MISC,
                Items.WATER_BUCKET,
                0.1f, 200, "smelting");


        // Missing recipe to blast/smelt Cinderscapes' Sulfur Ore into (refined) Sulfur
        offerBlasting(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Cinderscapes.NAMESPACE)),
                Collections.singletonList(CinderscapesItems.SULFUR_ORE),
                RecipeCategory.MISC,
                CinderscapesItems.SULFUR,
                0.1f, 100, "blasting");

        offerSmelting(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Cinderscapes.NAMESPACE)),
                Collections.singletonList(CinderscapesItems.SULFUR_ORE),
                RecipeCategory.MISC,
                CinderscapesItems.SULFUR,
                0.1f, 200, "smelting");


        // Missing recipes for making functional blocks from Volcanic Cobble
        new ShapedRecipeJsonBuilder(RecipeCategory.REDSTONE, Items.BREWING_STAND, 1)
                .group("brewing")
                .pattern(" b ")
                .pattern("ccc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .input('b', Items.BLAZE_ROD)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        new ShapedRecipeJsonBuilder(RecipeCategory.REDSTONE, Items.DISPENSER, 1)
                .group("dispenser")
                .pattern("ccc")
                .pattern("cbc")
                .pattern("crc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .input('r', Items.REDSTONE)
                .input('b', Items.BOW)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        new ShapedRecipeJsonBuilder(RecipeCategory.REDSTONE, Items.DROPPER, 1)
                .group("dropper")
                .pattern("ccc")
                .pattern("c c")
                .pattern("crc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .input('r', Items.REDSTONE)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        new ShapedRecipeJsonBuilder(RecipeCategory.DECORATIONS, Items.FURNACE, 1)
                .group("furnace")
                .pattern("ccc")
                .pattern("c c")
                .pattern("ccc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        new ShapedRecipeJsonBuilder(RecipeCategory.REDSTONE, Items.OBSERVER, 1)
                .group("observer")
                .pattern("ccc")
                .pattern("rrq")
                .pattern("ccc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .input('r', Items.REDSTONE)
                .input('q', ConventionalItemTags.QUARTZ)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        new ShapedRecipeJsonBuilder(RecipeCategory.REDSTONE, Items.PISTON, 1)
                .group("piston")
                .pattern("ppp")
                .pattern("cic")
                .pattern("crc")
                .input('c', TerrestriaItems.VOLCANIC_ROCK.cobblestone.full)
                .input('r', Items.REDSTONE)
                .input('i', Items.IRON_INGOT)
                .input('p', ItemTags.PLANKS)
                .criterion("has_volcanic_cobble", InventoryChangedCriterion.Conditions.items(TerrestriaItems.VOLCANIC_ROCK.cobblestone.full))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID)));

        // Missing volcanic gravel and sand recipes
        new ShapedRecipeJsonBuilder(RecipeCategory.BUILDING_BLOCKS, Items.COARSE_DIRT, 4)
                .group("dirt")
                .pattern("dg")
                .pattern("gd")
                .input('d', Items.DIRT)
                .input('g', BasaltCrusher.BLACK_GRAVEL_ITEM)
                .criterion("has_black_gravel", InventoryChangedCriterion.Conditions.items(BasaltCrusher.BLACK_GRAVEL_ITEM))
                .offerTo(withConditions(exporter, DefaultResourceConditions.allModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));

        createConcretePowder(Items.WHITE_CONCRETE_POWDER, Items.WHITE_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.LIGHT_GRAY_CONCRETE_POWDER, Items.LIGHT_GRAY_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.GRAY_CONCRETE_POWDER, Items.GRAY_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.BLACK_CONCRETE_POWDER, Items.BLACK_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.BROWN_CONCRETE_POWDER, Items.BROWN_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.RED_CONCRETE_POWDER, Items.RED_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.ORANGE_CONCRETE_POWDER, Items.ORANGE_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.YELLOW_CONCRETE_POWDER, Items.YELLOW_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.LIME_CONCRETE_POWDER, Items.LIME_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.GREEN_CONCRETE_POWDER, Items.GREEN_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.CYAN_CONCRETE_POWDER, Items.CYAN_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.LIGHT_BLUE_CONCRETE_POWDER, Items.LIGHT_BLUE_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.BLUE_CONCRETE_POWDER, Items.BLUE_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.PURPLE_CONCRETE_POWDER, Items.PURPLE_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.MAGENTA_CONCRETE_POWDER, Items.MAGENTA_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
        createConcretePowder(Items.PINK_CONCRETE_POWDER, Items.PINK_DYE)
                .offerTo(withConditions(exporter, DefaultResourceConditions.anyModLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
    }

    private static ShapelessRecipeJsonBuilder createConcretePowder(Item powder, Item dye) {
        return new ShapelessRecipeJsonBuilder(RecipeCategory.BUILDING_BLOCKS, powder, 8)
                .group("concrete")
                .input(ItemTags.SAND)
                .input(ItemTags.SAND)
                .input(ItemTags.SAND)
                .input(ItemTags.SAND)
                .input(CrossPollinationItemTags.COMMON_GRAVEL)
                .input(CrossPollinationItemTags.COMMON_GRAVEL)
                .input(CrossPollinationItemTags.COMMON_GRAVEL)
                .input(CrossPollinationItemTags.COMMON_GRAVEL)
                .input(dye)
                .criterion("has_dye", InventoryChangedCriterion.Conditions.items(dye));
    }

    @Override
    public String getName() {
        return "Cross-Pollination Recipes";
    }

    @Override
    protected Identifier getRecipeIdentifier(Identifier identifier) {
        return Identifier.of(CrossPollination.MOD_ID, identifier.getPath());
    }
}
