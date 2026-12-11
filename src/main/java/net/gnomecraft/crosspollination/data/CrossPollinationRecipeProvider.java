package net.gnomecraft.crosspollination.data;

import com.terraformersmc.terrestria.Terrestria;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.gnomecraft.basaltcrusher.BasaltCrusher;
import net.gnomecraft.crosspollination.CrossPollination;
import net.gnomecraft.crosspollination.fabricresourcecondition.CrossPollinationResourceConditions;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@NullMarked
public class CrossPollinationRecipeProvider extends FabricRecipeProvider {
    protected CrossPollinationRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                // Convenience additions
                shaped(RecipeCategory.BUILDING_BLOCKS, Items.GILDED_BLACKSTONE, 1)
                        .group("decoration")
                        .pattern("ggg")
                        .pattern("gbg")
                        .pattern("ggg")
                        .define('b', Items.BLACKSTONE)
                        .define('g', Items.GOLD_NUGGET)
                        .unlockedBy("has_blackstone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BLACKSTONE))
                        .save(withConditions(output, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableGildedBlackstone")));

                shapeless(RecipeCategory.BUILDING_BLOCKS, Items.GRASS_BLOCK, 1)
                        .group("dirt")
                        .requires(Items.DIRT)
                        .requires(Items.WHEAT_SEEDS)
                        .unlockedBy("has_seeds", InventoryChangeTrigger.TriggerInstance.hasItems(Items.WHEAT_SEEDS))
                        .save(withConditions(output, CrossPollinationResourceConditions.allConfigBooleansEnabled("dirtToGrassBlock")));

                shapeless(RecipeCategory.BUILDING_BLOCKS, Items.MOSS_BLOCK, 2)
                        .group("moss")
                        .requires(Items.BONE_MEAL)
                        .requires(Items.MOSS_CARPET)
                        .requires(Items.MOSS_CARPET)
                        .requires(Items.MOSS_CARPET)
                        .unlockedBy("has_moss", InventoryChangeTrigger.TriggerInstance.hasItems(Items.MOSS_CARPET))
                        .save(withConditions(output, CrossPollinationResourceConditions.allConfigBooleansEnabled("mossCarpetToBlocks")));

                shaped(RecipeCategory.TRANSPORTATION, Items.SADDLE, 1)
                        .group("saddle")
                        .pattern("lll")
                        .pattern("s s")
                        .pattern("i i")
                        .define('l', Items.LEATHER)
                        .define('s', Items.STRING)
                        .define('i', Items.IRON_INGOT)
                        .unlockedBy("has_leather", InventoryChangeTrigger.TriggerInstance.hasItems(Items.LEATHER))
                        .save(withConditions(output, CrossPollinationResourceConditions.allConfigBooleansEnabled("craftableSaddle")));


                // Missing volcanic gravel and sand recipes
                shaped(RecipeCategory.BUILDING_BLOCKS, Items.COARSE_DIRT, 4)
                        .group("dirt")
                        .pattern("dg")
                        .pattern("gd")
                        .define('d', Items.DIRT)
                        .define('g', Objects.requireNonNull(BasaltCrusher.VOLCANIC_GRAVEL_ITEM))
                        .unlockedBy("has_black_gravel", InventoryChangeTrigger.TriggerInstance.hasItems(BasaltCrusher.VOLCANIC_GRAVEL_ITEM))
                        .save(withConditions(output, ResourceConditions.allModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));

                createConcretePowder(Items.WHITE_CONCRETE_POWDER, Items.WHITE_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIGHT_GRAY_CONCRETE_POWDER, Items.LIGHT_GRAY_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.GRAY_CONCRETE_POWDER, Items.GRAY_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BLACK_CONCRETE_POWDER, Items.BLACK_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BROWN_CONCRETE_POWDER, Items.BROWN_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.RED_CONCRETE_POWDER, Items.RED_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.ORANGE_CONCRETE_POWDER, Items.ORANGE_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.YELLOW_CONCRETE_POWDER, Items.YELLOW_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIME_CONCRETE_POWDER, Items.LIME_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.GREEN_CONCRETE_POWDER, Items.GREEN_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.CYAN_CONCRETE_POWDER, Items.CYAN_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.LIGHT_BLUE_CONCRETE_POWDER, Items.LIGHT_BLUE_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.BLUE_CONCRETE_POWDER, Items.BLUE_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.PURPLE_CONCRETE_POWDER, Items.PURPLE_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.MAGENTA_CONCRETE_POWDER, Items.MAGENTA_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
                createConcretePowder(Items.PINK_CONCRETE_POWDER, Items.PINK_DYE)
                        .save(withConditions(output, ResourceConditions.anyModsLoaded(Terrestria.MOD_ID, BasaltCrusher.MOD_ID)));
            }

            private ShapelessRecipeBuilder createConcretePowder(Item powder, Item dye) {
                return shapeless(RecipeCategory.BUILDING_BLOCKS, powder, 8)
                        .group("concrete")
                        .requires(ItemTags.SAND)
                        .requires(ItemTags.SAND)
                        .requires(ItemTags.SAND)
                        .requires(ItemTags.SAND)
                        .requires(CrossPollinationItemTags.COMMON_GRAVEL)
                        .requires(CrossPollinationItemTags.COMMON_GRAVEL)
                        .requires(CrossPollinationItemTags.COMMON_GRAVEL)
                        .requires(CrossPollinationItemTags.COMMON_GRAVEL)
                        .requires(dye)
                        .unlockedBy("has_dye", InventoryChangeTrigger.TriggerInstance.hasItems(dye));
            }
        };
    }

    @Override
    public String getName() {
        return "Cross-Pollination Recipes";
    }

    @Override
    protected Identifier getRecipeIdentifier(Identifier identifier) {
        return Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, identifier.getPath());
    }
}
