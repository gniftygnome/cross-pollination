package net.gnomecraft.crosspollination.data;

import com.terraformersmc.cinderscapes.init.CinderscapesItems;
import com.terraformersmc.terrestria.init.TerrestriaItems;
import com.terraformersmc.traverse.item.TraverseItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.gnomecraft.crosspollination.tag.CrossPollinationItemTags;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class CrossPollinationItemTagProvider extends FabricTagProvider.ItemTagProvider {
    protected CrossPollinationItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void configure(RegistryWrapper.WrapperLookup registries) {
        valueLookupBuilder(CrossPollinationItemTags.COMMON_GRAVEL)
                .add(Items.GRAVEL);

        getTagBuilder(CrossPollinationItemTags.MODDED_FISHES)
                .addOptional(Identifier.of("croptopia", "anchovy"))
                .addOptional(Identifier.of("croptopia", "shrimp"))
                .addOptional(Identifier.of("croptopia", "tuna"))
                .addOptional(Identifier.of("exlinefishing", "anchovy"))
                .addOptional(Identifier.of("exlinefishing", "angelfish"))
                .addOptional(Identifier.of("exlinefishing", "arapaima"))
                .addOptional(Identifier.of("exlinefishing", "arowana"))
                .addOptional(Identifier.of("exlinefishing", "barbel_steed"))
                .addOptional(Identifier.of("exlinefishing", "barred_knifejaw"))
                .addOptional(Identifier.of("exlinefishing", "bass"))
                .addOptional(Identifier.of("exlinefishing", "bitterling"))
                .addOptional(Identifier.of("exlinefishing", "bluegill"))
                .addOptional(Identifier.of("exlinefishing", "brook_trout"))
                .addOptional(Identifier.of("exlinefishing", "carp"))
                .addOptional(Identifier.of("exlinefishing", "catfish"))
                .addOptional(Identifier.of("exlinefishing", "cherry_salmon"))
                .addOptional(Identifier.of("exlinefishing", "coelacanth"))
                .addOptional(Identifier.of("exlinefishing", "crawfish"))
                .addOptional(Identifier.of("exlinefishing", "crucian_carp"))
                .addOptional(Identifier.of("exlinefishing", "dab"))
                .addOptional(Identifier.of("exlinefishing", "dace"))
                .addOptional(Identifier.of("exlinefishing", "eel"))
                .addOptional(Identifier.of("exlinefishing", "freshwater_goby"))
                .addOptional(Identifier.of("exlinefishing", "frog"))
                .addOptional(Identifier.of("exlinefishing", "giant_catfish"))
                .addOptional(Identifier.of("exlinefishing", "giant_snakehead"))
                .addOptional(Identifier.of("exlinefishing", "goldfish"))
                .addOptional(Identifier.of("exlinefishing", "guppy"))
                .addOptional(Identifier.of("exlinefishing", "horse_mackerel"))
                .addOptional(Identifier.of("exlinefishing", "jellyfish"))
                .addOptional(Identifier.of("exlinefishing", "killifish"))
                .addOptional(Identifier.of("exlinefishing", "koi"))
                .addOptional(Identifier.of("exlinefishing", "large_bass"))
                .addOptional(Identifier.of("exlinefishing", "large_char"))
                .addOptional(Identifier.of("exlinefishing", "loach"))
                .addOptional(Identifier.of("exlinefishing", "marlin"))
                .addOptional(Identifier.of("exlinefishing", "octopus"))
                .addOptional(Identifier.of("exlinefishing", "olive_flounder"))
                .addOptional(Identifier.of("exlinefishing", "pale_chub"))
                .addOptional(Identifier.of("exlinefishing", "piranha"))
                .addOptional(Identifier.of("exlinefishing", "pond_smelt"))
                .addOptional(Identifier.of("exlinefishing", "popeyed_goldfish"))
                .addOptional(Identifier.of("exlinefishing", "rainbow_trout"))
                .addOptional(Identifier.of("exlinefishing", "red_snapper"))
                .addOptional(Identifier.of("exlinefishing", "sea_bass"))
                .addOptional(Identifier.of("exlinefishing", "seahorse"))
                .addOptional(Identifier.of("exlinefishing", "small_bass"))
                .addOptional(Identifier.of("exlinefishing", "squid"))
                .addOptional(Identifier.of("exlinefishing", "stringfish"))
                .addOptional(Identifier.of("exlinefishing", "sweetfish"));

        getTagBuilder(CrossPollinationItemTags.MODDED_VEG)
                .addOptional(Identifier.of("croptopia", "sea_lettuce"));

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
