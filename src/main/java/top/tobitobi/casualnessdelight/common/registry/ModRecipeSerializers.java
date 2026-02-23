package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCookingSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;

import java.util.function.Supplier;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, CasualnessDelight.MODID);

    public static final Supplier<RecipeSerializer<DeepFryingRecipe>> DEEP_FRYING = RECIPE_SERIALIZERS.register("deep_frying",
            () -> new SimpleCookingSerializer<>(DeepFryingRecipe::new, 200));
}
