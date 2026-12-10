package net.gnomecraft.crosspollination.fabricresourcecondition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.minecraft.resources.RegistryOps;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.List;

@NullMarked
public record ConfigBooleansResourceCondition(List<String> values, boolean requireAll) implements ResourceCondition {
    public static final MapCodec<ConfigBooleansResourceCondition> ALL_CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Codec.STRING.listOf().fieldOf("values").forGetter(ConfigBooleansResourceCondition::values)
            ).apply(instance, values -> new ConfigBooleansResourceCondition(values, true)));

    public static final MapCodec<ConfigBooleansResourceCondition> ANY_CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Codec.STRING.listOf().fieldOf("values").forGetter(ConfigBooleansResourceCondition::values)
            ).apply(instance, values -> new ConfigBooleansResourceCondition(values, false)));

    @Override
    public ResourceConditionType<?> getType() {
        return requireAll
                ? CrossPollinationResourceConditions.ALL_CONFIG_BOOLEANS_ENABLED
                : CrossPollinationResourceConditions.ANY_CONFIG_BOOLEANS_ENABLED;
    }

    @Override
    public boolean test(RegistryOps.@Nullable RegistryInfoLookup registryLookup) {
        return ResourceConditionsImpl.configBooleanEnabled(this.values, this.requireAll);
    }
}
