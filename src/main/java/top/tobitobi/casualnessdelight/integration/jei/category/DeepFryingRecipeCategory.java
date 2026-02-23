package top.tobitobi.casualnessdelight.integration.jei.category;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.Nullable;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import top.tobitobi.casualnessdelight.common.utility.RecipeUtils;
import top.tobitobi.casualnessdelight.common.utility.TextUtils;
import top.tobitobi.casualnessdelight.integration.jei.CDRecipeTypes;


public class DeepFryingRecipeCategory implements IRecipeCategory<RecipeHolder<DeepFryingRecipe>> {
    public static final int OUTPUT_GRID_X = 76;
    public static final int OUTPUT_GRID_Y = 10;
    private final IDrawable slot;
    private final Component title;
    private final IDrawable background;
    private final IDrawable icon;

    public DeepFryingRecipeCategory(IGuiHelper helper) {
        title = TextUtils.getTranslation("jei.deep_frying");
        ResourceLocation backgroundImage = ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, "textures/gui/jei/deep_frying.png");
        slot = helper.createDrawable(backgroundImage, 0, 58, 18, 18);
        background = helper.createDrawable(backgroundImage, 0, 0, 117, 57);
        icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModItems.DEEP_FRYING_PAN.get()));
    }

    @Override
    public RecipeType<RecipeHolder<DeepFryingRecipe>> getRecipeType() {
        return CDRecipeTypes.DEEP_FRYING;
    }

    @Override
    public Component getTitle() {
        return this.title;
    }
    @Override
    public IDrawable getBackground() {
        return this.background;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<DeepFryingRecipe> holder, IFocusGroup focusGroup) {
        DeepFryingRecipe recipe = holder.value();
        builder.addSlot(RecipeIngredientRole.INPUT, 16, 8).addIngredients(recipe.getIngredients().get(0));

        ItemStack resultStack = RecipeUtils.getResultItem(recipe);
        builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_GRID_X + 10, OUTPUT_GRID_Y + 10).addItemStack(resultStack);
    }

    @Override
    public void draw(RecipeHolder<DeepFryingRecipe> holder, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        int xOffset = 9;
        int yOffset = 9;
        slot.draw(guiGraphics, OUTPUT_GRID_X + xOffset, OUTPUT_GRID_Y + yOffset);
    }
}
