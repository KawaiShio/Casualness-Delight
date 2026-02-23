package top.tobitobi.casualnessdelight.common.crafting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import top.tobitobi.casualnessdelight.common.registry.ModBlocks;
import top.tobitobi.casualnessdelight.common.registry.ModRecipeSerializers;
import top.tobitobi.casualnessdelight.common.registry.ModRecipeTypes;

import java.util.List;

public class DeepFryingRecipe extends AbstractCookingRecipe {

    public DeepFryingRecipe(String group, CookingBookCategory category, Ingredient ingredient, ItemStack output, float experience, int cookingTime){
        super(ModRecipeTypes.DEEP_FRYING.get(),group,category,ingredient,output,experience,cookingTime);
    }


    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.DEEP_FRYING.get();
    }
    public ItemStack getToastSymbol() {
        return new ItemStack(ModBlocks.DEEP_FRYING_PAN.get());
    }


}