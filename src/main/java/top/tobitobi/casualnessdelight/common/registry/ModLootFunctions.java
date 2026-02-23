package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.loot.function.CopyDeepFryingPanFunction;

import java.util.function.Supplier;

public class ModLootFunctions
{
    public static final DeferredRegister<LootItemFunctionType<?>> LOOT_FUNCTIONS = DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, CasualnessDelight.MODID);

    public static final Supplier<LootItemFunctionType<CopyDeepFryingPanFunction>> COPY_DEEP_FRYING_PAN = LOOT_FUNCTIONS.register("copy_deep_frying_pan", () -> new LootItemFunctionType<>(CopyDeepFryingPanFunction.CODEC));
}
