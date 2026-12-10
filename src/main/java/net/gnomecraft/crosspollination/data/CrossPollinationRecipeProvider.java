package net.gnomecraft.crosspollination.data;

import com.terraformersmc.terrestria.Terrestria;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.gnomecraft.basaltcrusher.BasaltCrusher;
import net.gnomecraft.crosspollination.CrossPollination;
import net.gnomecraft.crosspollination.fabricresourcecondition.CrossPollinationResourceConditions;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class CrossPollinationRecipeProvider extends FabricRecipeProvider {
    protected CrossPollinationRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registryLookup, RecipeExporter exporter) {
        return new RecipeGenerator(registryLookup, exporter) {
            @Override
            public void generate() {
                // Convenience additions
                createShaped(RecipeCategory.BUILDING_BLOCKS, Items.GILDED_BLACKSTONE, 1)
                        .group("decoration")
                        .pattern("ggg")
                        .pattern("gbg")
                        .pattern("ggg")
                        .input('b', Items.BLACKSTONE)
                        .input('g', Items.GOLD_NUGGET)
                        .criterion("has_blackstone", InventoryChangedCriterion.Conditions.items(Items.BLACKSTONE))
                        .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableGildedBlackstone")));

                createShapeless(RecipeCategory.BUILDING_BLOCKS, Items.GRASS_BLOCK, 1)
                        .group("dirt")
                        .input(Items.DIRT)
                        .input(Items.WHEAT_SEEDS)
                        .criterion("has_seeds", InventoryChangedCriterion.Conditions.items(Items.WHEAT_SEEDS))
                        .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("dirtToGrassBlock")));

                createShapeless(RecipeCategory.BUILDING_BLOCKS, Items.MOSS_BLOCK, 2)
                        .group("moss")
                        .input(Items.BONE_MEAL)
                        .input(Items.MOSS_CARPET)
                        .input(Items.MOSS_CARPET)
                        .input(Items.MOSS_CARPET)
                        .criterion("has_moss", InventoryChangedCriterion.Conditions.items(Items.MOSS_CARPET))
                        .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("mossCarpetToBlocks")));

                createShaped(RecipeCategory.TRANSPORTATION, Items.SADDLE, 1)
                        .group("saddle")
                        .pattern("lll")
                        .pattern("s s")
                        .pattern("i i")
                        .input('l', Items.LEATHER)
                        .input('s', Items.STRING)
                        .input('i', Items.IRON_INGOT)
                        .criterion("has_leather", InventoryChangedCriterion.Conditions.items(Items.LEATHER))
                        .offerTo(withConditions(exporter, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableSaddle")));


                // Missing volcanic gravel and sand recipes
                createShaped(RecipeCategory.BUILDING_BLOCKS, Items.COARSE_DIRT, 4)
                        .group("dirt")
                        .pattern("dg")
                        .pattern("gd")
                        .input('d', Items.DIRT)
                        .input('g', BasaltCrusher.VOLCANIC_GRAVEL_ITEM)
                        .criterion("has_black_gravel", InventoryChangedCriterion.Conditions.items(BasaltCrusher.VOLCANIC_GRAVEL_ITEM))
                        .offerTo(withConditions(exporter, ResourceConditions.allModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));

                createConcretePowder(Items.WHITE_CONCRETE_POWDER, Items.WHITE_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIGHT_GRAY_CONCRETE_POWDER, Items.LIGHT_GRAY_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.GRAY_CONCRETE_POWDER, Items.GRAY_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BLACK_CONCRETE_POWDER, Items.BLACK_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BROWN_CONCRETE_POWDER, Items.BROWN_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.RED_CONCRETE_POWDER, Items.RED_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.ORANGE_CONCRETE_POWDER, Items.ORANGE_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.YELLOW_CONCRETE_POWDER, Items.YELLOW_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIME_CONCRETE_POWDER, Items.LIME_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.GREEN_CONCRETE_POWDER, Items.GREEN_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.CYAN_CONCRETE_POWDER, Items.CYAN_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIGHT_BLUE_CONCRETE_POWDER, Items.LIGHT_BLUE_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BLUE_CONCRETE_POWDER, Items.BLUE_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.PURPLE_CONCRETE_POWDER, Items.PURPLE_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.MAGENTA_CONCRETE_POWDER, Items.MAGENTA_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.PINK_CONCRETE_POWDER, Items.PINK_DYE)
                        .offerTo(withConditions(exporter, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
            }

            private ShapelessRecipeJsonBuilder createConcretePowder(Item powder, Item dye) {
                return createShapeless(RecipeCategory.BUILDING_BLOCKS, powder, 8)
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
        };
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
