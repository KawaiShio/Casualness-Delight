package top.tobitobi.casualnessdelight.integration.jei;


import mezz.jei.api.recipe.RecipeType;
import net.minecraft.world.item.crafting.RecipeHolder;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;
import top.tobitobi.casualnessdelight.common.registry.ModRecipeTypes;

public class CDRecipeTypes {
    public static final RecipeType<RecipeHolder<DeepFryingRecipe>> DEEP_FRYING = RecipeType.createFromVanilla(ModRecipeTypes.DEEP_FRYING.get());
}
