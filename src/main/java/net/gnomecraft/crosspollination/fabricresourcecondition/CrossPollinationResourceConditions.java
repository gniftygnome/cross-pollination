package net.gnomecraft.crosspollination.fabricresourcecondition;

import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.gnomecraft.crosspollination.CrossPollination;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class CrossPollinationResourceConditions {
    public static final ResourceConditionType<ConfigBooleansResourceCondition> ALL_CONFIG_BOOLEANS_ENABLED =
            ResourceConditionType.create(
                    Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, "all_config_booleans_enabled"),
                    ConfigBooleansResourceCondition.ALL_CODEC
            );

    public static final ResourceConditionType<ConfigBooleansResourceCondition> ANY_CONFIG_BOOLEANS_ENABLED =
            ResourceConditionType.create(
                    Identifier.fromNamespaceAndPath(CrossPollination.MOD_ID, "any_config_booleans_enabled"),
                    ConfigBooleansResourceCondition.ANY_CODEC
            );

    /**
     * Create a condition that returns true if all of the passed config booleans are enabled.
     */
    public static ResourceCondition allConfigBooleansEnabled(String... configBooleans) {
        return ResourceConditionsImpl.configBooleans(true, configBooleans);
    }

    /**
     * Create a condition that returns true if at least one of the passed config booleans is enabled.
     */
    public static ResourceCondition anyConfigBooleansEnabled(String... configBooleans) {
        return ResourceConditionsImpl.configBooleans(false, configBooleans);
    }

    public static void init() {
        ResourceConditions.register(ALL_CONFIG_BOOLEANS_ENABLED);
        ResourceConditions.register(ANY_CONFIG_BOOLEANS_ENABLED);
    }
}
