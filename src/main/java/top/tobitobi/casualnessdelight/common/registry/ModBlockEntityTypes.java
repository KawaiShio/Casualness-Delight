package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.block.entity.DeepFryingPanBlockEntity;

import java.util.function.Supplier;

public class ModBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> TILES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CasualnessDelight.MODID);
    public static final Supplier<BlockEntityType<DeepFryingPanBlockEntity>> DEEP_FRYING_PAN = TILES.register("deep_frying_pan",
            () -> BlockEntityType.Builder.of(DeepFryingPanBlockEntity::new, ModBlocks.DEEP_FRYING_PAN.get()).build(null));
}
