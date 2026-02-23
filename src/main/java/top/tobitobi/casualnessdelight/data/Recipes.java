package top.tobitobi.casualnessdelight.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import top.tobitobi.casualnessdelight.data.recipe.*;

import java.util.concurrent.CompletableFuture;

public class Recipes extends RecipeProvider {
    public Recipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        DeepFryingRecipes.register(output);
        SmeltingRecipes.register(output);
        CraftingRecipes.register(output);
        CuttingRecipes.register(output);
        CookingRecipes.register(output);
    }
}
