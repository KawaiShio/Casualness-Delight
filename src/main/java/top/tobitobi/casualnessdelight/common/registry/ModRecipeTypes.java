package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;

import java.util.function.Supplier;

public class ModRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, CasualnessDelight.MODID);
    public static final Supplier<RecipeType<DeepFryingRecipe>> DEEP_FRYING = RECIPE_TYPES.register("deep_frying", () -> registerRecipeType("deep_frying"));

    public static <T extends Recipe<?>> RecipeType<T> registerRecipeType(final String identifier) {
        return new RecipeType<>()
        {
            public String toString() {
                return CasualnessDelight.MODID + ":" + identifier;
            }
        };
    }
}
