package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.block.*;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.block.WildCropBlock;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CasualnessDelight.MODID);
    public static final DeferredBlock<Block> STARGAZY_PIE = BLOCKS.register("stargazy_pie",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.STARGAZY_PIE_SLICE));
    public static final DeferredBlock<Block> QUICHE_LORRAINE = BLOCKS.register("quiche_lorraine",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.QUICHE_LORRAINE_SLICE));
    //cheese_wheel
    public static final DeferredBlock<Block> RAW_CHEESE_WHEEL = BLOCKS.register("raw_cheese_wheel",
            () -> new RawCheeseWheelBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> CHEESE_WHEEL = BLOCKS.register("cheese_wheel",
            () -> new CheeseWheelBlock(Block.Properties.ofFullCopy(Blocks.CAKE),ModItems.CHEESE_WHEEL_SLICE));
    //Large Meal
    public static final DeferredBlock<Block> PAPER_WRAPPED_FISH = BLOCKS.register("paper_wrapped_fish",
            () -> new PaperWrappedFishBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> BOBO_CHICKEN = BLOCKS.register("bobo_chicken",
            () -> new BoboChickenBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> DEEP_FRYING_PAN = BLOCKS.register("deep_frying_pan",
            () -> new DeepFryingPanBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(0.5F, 6.0F).sound(SoundType.LANTERN)));
    public static final DeferredBlock<Block> SPRING_ROLL_MEDLEY = BLOCKS.register("spring_roll_medley",
            () -> new SpringRollMedleyBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> SWEET_RICE = BLOCKS.register("sweet_rice",
            () -> new SweetRiceBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    //Wild Crops
    public static final DeferredBlock<Block> WILD_CAPSICUMS = BLOCKS.register("wild_capsicums",
            () -> new WildCropBlock(MobEffects.FIRE_RESISTANCE, 6, BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    //Crops
    public static final DeferredBlock<Block> BUDDING_CAPSICUMS_CROP = BLOCKS.register("budding_capsicums_crop",
            () -> new BuddingCapsicumsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<Block> CAPSICUMS_CROP = BLOCKS.register("capsicums_crop",
            () -> new CapsicumsVineBlock(BlockBehaviour.Properties.of().noCollission().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
}