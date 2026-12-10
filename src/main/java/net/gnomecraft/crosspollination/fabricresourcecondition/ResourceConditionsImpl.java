package net.gnomecraft.crosspollination.fabricresourcecondition;

import com.google.common.base.Preconditions;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.gnomecraft.crosspollination.CrossPollination;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.List;

@NullMarked
public class ResourceConditionsImpl {
    protected static ResourceCondition configBooleans(boolean requireAll, String... configBooleans) {
        Preconditions.checkArgument(configBooleans.length > 0, "Must register at least one config boolean.");
        return new ConfigBooleansResourceCondition(List.of(configBooleans), requireAll);
    }

    protected static boolean configBooleanEnabled(List<String> values, boolean and) {
        for (String fieldName : values) {
            if (getConfigBooleanByName(CrossPollination.getConfig(), fieldName) != and) {
                return !and;
            }
        }

        return and;
    }

    @Nullable
    private static Object getConfigFieldByName(Object config, String name) {
        try {
            Field field = config.getClass().getDeclaredField(name);
            field.setAccessible(true);
            return field.get(config);
        } catch (Exception ignored) {
            return null;
        }
    }

    private static boolean getConfigBooleanByName(Object config, String name) {
        Object value = getConfigFieldByName(config, name);
        if (value instanceof Boolean) {
            return (boolean) value;
        } else {
            CrossPollination.LOGGER.warn("ResourceCondition requested invalid boolean config option: {}", name);
            return false;
        }
    }
}
