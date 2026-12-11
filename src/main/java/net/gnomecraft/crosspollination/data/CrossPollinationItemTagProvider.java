package net.gnomecraft.crosspollination.data;

import com.terraformersmc.cinderscapes.init.CinderscapesItems;
import com.terraformersmc.terrestria.init.TerrestriaItems;
import com.terraformersmc.traverse.item.TraverseItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class CrossPollinationItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    protected CrossPollinationItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(CrossPollinationItemTags.COMMON_GRAVEL)
                .add(Items.GRAVEL);

        getOrCreateRawBuilder(CrossPollinationItemTags.MODDED_FISHES)
                .addOptionalElement(Identifier.fromNamespaceAndPath("cozys-improved-cats", "ancient_cod"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("cozys-improved-cats", "ancient_salmon"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("croptopia", "anchovy"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("croptopia", "shrimp"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("croptopia", "tuna"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "anchovy"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "angelfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "arapaima"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "arowana"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "barbel_steed"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "barred_knifejaw"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "bass"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "bitterling"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "bluegill"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "brook_trout"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "carp"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "catfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "cherry_salmon"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "coelacanth"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "crawfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "crucian_carp"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "dab"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "dace"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "eel"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "freshwater_goby"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "frog"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "giant_catfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "giant_snakehead"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "goldfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "guppy"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "horse_mackerel"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "jellyfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "killifish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "koi"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "large_bass"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "large_char"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "loach"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "marlin"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "octopus"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "olive_flounder"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "pale_chub"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "piranha"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "pond_smelt"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "popeyed_goldfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "rainbow_trout"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "red_snapper"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "sea_bass"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "seahorse"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "small_bass"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "squid"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "stringfish"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("exlinefishing", "sweetfish"));

        getOrCreateRawBuilder(CrossPollinationItemTags.MODDED_VEG)
                .addOptionalElement(Identifier.fromNamespaceAndPath("alexsmobs", "acacia_blossom"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("alexsmobs", "banana"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("alexsmobs", "banana_peel"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("croptopia", "sea_lettuce"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("livingthings", "banana"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("spanishdelight", "garlic"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("spanishdelight", "green_bean"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("spanishdelight", "green_pepper"))
                .addOptionalElement(Identifier.fromNamespaceAndPath("spanishdelight", "red_pepper"));

        valueLookupBuilder(CrossPollinationItemTags.MODDED_STRIPPED_LOGS)
                .add(CinderscapesItems.STRIPPED_SCORCHED_STEM)
                .add(CinderscapesItems.STRIPPED_UMBRAL_STEM)
                .add(TerrestriaItems.CYPRESS.strippedLog)
                .add(TerrestriaItems.CYPRESS.strippedQuarterLog)
                .add(TerrestriaItems.HEMLOCK.strippedLog)
                .add(TerrestriaItems.HEMLOCK.strippedQuarterLog)
                .add(TerrestriaItems.JAPANESE_MAPLE.strippedLog)
                .add(TerrestriaItems.RAINBOW_EUCALYPTUS.strippedLog)
                .add(TerrestriaItems.RAINBOW_EUCALYPTUS.strippedQuarterLog)
                .add(TerrestriaItems.REDWOOD.strippedLog)
                .add(TerrestriaItems.REDWOOD.strippedQuarterLog)
                .add(TerrestriaItems.RUBBER.strippedLog)
                .add(TerrestriaItems.SAKURA.strippedLog)
                .add(TerrestriaItems.STRIPPED_SMALL_OAK_LOG)
                .add(TerrestriaItems.WILLOW.strippedLog)
                .add(TerrestriaItems.YUCCA_PALM.strippedLog)
                .add(TraverseItems.STRIPPED_FIR_LOG);

        valueLookupBuilder(CrossPollinationItemTags.MODDED_STRIPPED_WOOD)
                .add(CinderscapesItems.STRIPPED_SCORCHED_HYPHAE)
                .add(CinderscapesItems.STRIPPED_UMBRAL_HYPHAE)
                .add(TerrestriaItems.CYPRESS.strippedWood)
                .add(TerrestriaItems.HEMLOCK.strippedWood)
                .add(TerrestriaItems.JAPANESE_MAPLE.strippedWood)
                .add(TerrestriaItems.RAINBOW_EUCALYPTUS.strippedWood)
                .add(TerrestriaItems.REDWOOD.strippedWood)
                .add(TerrestriaItems.RUBBER.strippedWood)
                .add(TerrestriaItems.WILLOW.strippedWood)
                .add(TraverseItems.STRIPPED_FIR_WOOD);
    }
}
