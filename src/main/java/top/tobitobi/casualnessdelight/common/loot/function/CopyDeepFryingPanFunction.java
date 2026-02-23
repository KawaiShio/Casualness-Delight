package top.tobitobi.casualnessdelight.common.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.block.entity.DeepFryingPanBlockEntity;
import top.tobitobi.casualnessdelight.common.registry.ModLootFunctions;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class CopyDeepFryingPanFunction extends LootItemConditionalFunction
{
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(CasualnessDelight.MODID, "copy_deep_frying_pan");

    public static final MapCodec<CopyDeepFryingPanFunction> CODEC = RecordCodecBuilder.mapCodec(
            instance -> commonFields(instance).apply(instance, CopyDeepFryingPanFunction::new)
    );

    private CopyDeepFryingPanFunction(List<LootItemCondition> conditions) {
        super(conditions);
    }

    public static Builder<?> builder() {
        return simpleBuilder(CopyDeepFryingPanFunction::new);
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        BlockEntity tile = context.getParamOrNull(LootContextParams.BLOCK_ENTITY);
        if (tile instanceof DeepFryingPanBlockEntity blockEntity) {
            stack = blockEntity.getDeepFryingPanAsItem();
        }
        return stack;
    }

    @Override
    public LootItemFunctionType<CopyDeepFryingPanFunction> getType() {
        return ModLootFunctions.COPY_DEEP_FRYING_PAN.get();
    }
}
