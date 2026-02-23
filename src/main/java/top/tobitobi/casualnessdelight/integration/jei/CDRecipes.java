package top.tobitobi.casualnessdelight.integration.jei;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;
import top.tobitobi.casualnessdelight.common.registry.ModRecipeTypes;

import java.util.List;

public class CDRecipes {
    private final RecipeManager recipeManager;

    public CDRecipes() {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;

        if (level != null) {
            this.recipeManager = level.getRecipeManager();
        } else {
            throw new NullPointerException("minecraft world must not be null.");
        }
    }

    public List<RecipeHolder<DeepFryingRecipe>> getDeepFryingRecipes() {
        return recipeManager.getAllRecipesFor(ModRecipeTypes.DEEP_FRYING.get());
    }
}
