package top.tobitobi.casualnessdelight.common.registry;

import com.google.common.collect.Sets;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.function.Supplier;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, CasualnessDelight.MODID);
    public static LinkedHashSet<Supplier<Item>> CREATIVE_TAB_ITEMS = Sets.newLinkedHashSet();
    //========== 核心注册方法 ==========//
    public static Supplier<Item> registerWithTab(final String name, final Supplier<Item> supplier) {
        Supplier<Item> block = ITEMS.register(name, supplier);
        CREATIVE_TAB_ITEMS.add(block);
        return block;
    }

    //========== 辅助方法 ==========//
    public static Item.Properties basicItem() {
        return new Item.Properties();
    }

    public static Item.Properties foodItem(FoodProperties food) {
        return new Item.Properties().food(food);
    }

    public static Item.Properties bowlFoodItem(FoodProperties food) {
        return new Item.Properties().food(food).craftRemainder(Items.BOWL).stacksTo(16);
    }

    //========== 完整物品注册 ==========//
    // 主菜类
    public static final Supplier<Item> FISH_AND_CHIPS = registerWithTab("fish_and_chips",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.FISH_AND_CHIPS.getFoodProperties()), false));

    public static final Supplier<Item> YORKSHIRE_PUDDING = registerWithTab("yorkshire_pudding",
            () -> new ConsumableItem(foodItem(FoodValues.YORKSHIRE_PUDDING.getFoodProperties())));

    public static final Supplier<Item> BEEF_NOODLES = registerWithTab("beef_noodles",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.BEEF_NOODLES.getFoodProperties()), true));

    // 幻影系列
    public static final Supplier<Item> PHANTOM_DUMPLINGS = registerWithTab("phantom_dumplings",
            () -> new ConsumableItem(foodItem(FoodValues.PHANTOM_DUMPLINGS.getFoodProperties()), true));

    public static final Supplier<Item> PHANTOM_PUFF = registerWithTab("phantom_puff",
            () -> new ConsumableItem(foodItem(FoodValues.PHANTOM_PUFF.getFoodProperties()), true));

    // 馅饼类
    public static final Supplier<Item> QUICHE_LORRAINE = registerWithTab("quiche_lorraine",
            () -> new BlockItem(ModBlocks.QUICHE_LORRAINE.get(), basicItem()));

    public static final Supplier<Item> QUICHE_LORRAINE_SLICE = registerWithTab("quiche_lorraine_slice",
            () -> new ConsumableItem(foodItem(FoodValues.QUICHE_LORRAINE_SLICE.getFoodProperties()), true));

    public static final Supplier<Item> STARGAZY_PIE = registerWithTab("stargazy_pie",
            () -> new BlockItem(ModBlocks.STARGAZY_PIE.get(), basicItem()));

    public static final Supplier<Item> STARGAZY_PIE_SLICE = registerWithTab("stargazy_pie_slice",
            () -> new ConsumableItem(foodItem(FoodValues.STARGAZY_PIE_SLICE.getFoodProperties()), false, true));

    // 奶酪系列
    public static final Supplier<Item> RAW_CHEESE_WHEEL = registerWithTab("raw_cheese_wheel",
            () -> new BlockItem(ModBlocks.RAW_CHEESE_WHEEL.get(), basicItem()));

    public static final Supplier<Item> CHEESE_WHEEL = registerWithTab("cheese_wheel",
            () -> new BlockItem(ModBlocks.CHEESE_WHEEL.get(), basicItem()));

    public static final Supplier<Item> CHEESE_WHEEL_SLICE = registerWithTab("cheese_wheel_slice",
            () -> new ConsumableItem(new Item.Properties().food(FoodValues.CHEESE_WHEEL_SLICE.getFoodProperties())));

    // 纸包系列
    public static final Supplier<Item> PAPER_WRAPPED_FISH = registerWithTab("paper_wrapped_fish",
            () -> new BlockItem(ModBlocks.PAPER_WRAPPED_FISH.get(), basicItem()));

    public static final Supplier<Item> BOBO_CHICKEN = registerWithTab("bobo_chicken",
            () -> new BlockItem(ModBlocks.BOBO_CHICKEN.get(), basicItem()));

    // 小吃类
    public static final Supplier<Item> SPICY_STRIPS = registerWithTab("spicy_strips",
            () -> new ConsumableItem(foodItem(FoodValues.SPICY_STRIPS.getFoodProperties()), true));

    public static final Supplier<Item> GREEN_TONGUE = registerWithTab("green_tongue",
            () -> new ConsumableItem(foodItem(FoodValues.GREEN_TONGUE.getFoodProperties()), true));

    // 面筋系列
    public static final Supplier<Item> RAW_GLUTEN = registerWithTab("raw_gluten",
            () -> new Item(basicItem()));

    public static final Supplier<Item> GLUTEN = registerWithTab("gluten",
            () -> new Item(basicItem()));

    public static final Supplier<Item> GLUTEN_SKEWER = registerWithTab("gluten_skewer",
            () -> new Item(basicItem()));

    public static final Supplier<Item> ROAST_GLUTEN = registerWithTab("roast_gluten",
            () -> new ConsumableItem(foodItem(FoodValues.ROAST_GLUTEN.getFoodProperties())));

    // 驴肉系列
    public static final Supplier<Item> RAW_DONKEY_MEAT = registerWithTab("raw_donkey_meat",
            () -> new ConsumableItem(foodItem(FoodValues.RAW_DONKEY_MEAT.getFoodProperties())));

    public static final Supplier<Item> COOKED_DONKEY_MEAT = registerWithTab("cooked_donkey_meat",
            () -> new ConsumableItem(foodItem(FoodValues.COOKED_DONKEY_MEAT.getFoodProperties())));

    public static final Supplier<Item> DONKEY_BURGER = registerWithTab("donkey_burger",
            () -> new ConsumableItem(new Item.Properties().food(FoodValues.DONKEY_BURGER.getFoodProperties())));

    // 其他容器食品
    public static final Supplier<Item> BOWL_OF_PAPER_WRAPPED_FISH = registerWithTab("bowl_of_paper_wrapped_fish",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.BOWL_OF_PAPER_WRAPPED_FISH.getFoodProperties()), true));

    // 鸡公煲系列
    public static final Supplier<Item> RAW_POTATO_BOBO_CHICKEN = registerWithTab("raw_potato_bobo_chicken",
            () -> new ConsumableItem(basicItem()));

    public static final Supplier<Item> RAW_CABBAGE_BOBO_CHICKEN = registerWithTab("raw_cabbage_bobo_chicken",
            () -> new ConsumableItem(basicItem()));

    public static final Supplier<Item> RAW_CHICKEN_BOBO_CHICKEN = registerWithTab("raw_chicken_bobo_chicken",
            () -> new ConsumableItem(basicItem()));

    public static final Supplier<Item> POTATO_BOBO_CHICKEN = registerWithTab("potato_bobo_chicken",
            () -> new ConsumableItem(foodItem(FoodValues.POTATO_BOBO_CHICKEN.getFoodProperties()), true));

    public static final Supplier<Item> CABBAGE_BOBO_CHICKEN = registerWithTab("cabbage_bobo_chicken",
            () -> new ConsumableItem(foodItem(FoodValues.CABBAGE_BOBO_CHICKEN.getFoodProperties()), true));

    public static final Supplier<Item> CHICKEN_BOBO_CHICKEN = registerWithTab("chicken_bobo_chicken",
            () -> new ConsumableItem(foodItem(FoodValues.CHICKEN_BOBO_CHICKEN.getFoodProperties()), true));

    // 土豆制品
    public static final Supplier<Item> POTATO_SLICE = registerWithTab("potato_slice",
            () -> new Item(basicItem()));

    public static final Supplier<Item> POTATO_CHIP = registerWithTab("potato_chip",
            () -> new ConsumableItem(foodItem(FoodValues.POTATO_CHIP.getFoodProperties())));

    // 春卷系列
    public static final Supplier<Item> RAW_SPRING_ROLL = registerWithTab("raw_spring_roll",
            () -> new Item(basicItem()));

    public static final Supplier<Item> SPRING_ROLL = registerWithTab("spring_roll",
            () -> new ConsumableItem(foodItem(FoodValues.SPRING_ROLL.getFoodProperties())));

    public static final Supplier<Item> SPRING_ROLL_MEDLEY = registerWithTab("spring_roll_medley",
            () -> new BlockItem(ModBlocks.SPRING_ROLL_MEDLEY.get(), basicItem()));

    // 炸物系列
    public static final Supplier<Item> FRIED_CHICKEN_CHIP = registerWithTab("fried_chicken_chip",
            () -> new ConsumableItem(foodItem(FoodValues.FRIED_CHICKEN_CHIP.getFoodProperties())));

    public static final Supplier<Item> FRIED_FISH = registerWithTab("fried_fish",
            () -> new ConsumableItem(foodItem(FoodValues.FRIED_FISH.getFoodProperties())));

    public static final Supplier<Item> TONKATSU = registerWithTab("tonkatsu",
            () -> new ConsumableItem(foodItem(FoodValues.TONKATSU.getFoodProperties())));

    public static final Supplier<Item> DEEP_FRYING_PAN = registerWithTab("deep_frying_pan",
            () -> new BlockItem(ModBlocks.DEEP_FRYING_PAN.get(), basicItem()));


    // 甜点系列
    public static final Supplier<Item> SWEET_RICE = registerWithTab("sweet_rice",
            () -> new BlockItem(ModBlocks.SWEET_RICE.get(), basicItem()));

    public static final Supplier<Item> BOWL_OF_SWEET_RICE = registerWithTab("bowl_of_sweet_rice",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.BOWL_OF_SWEET_RICE.getFoodProperties())));

    // 辣椒系列
    public static final Supplier<Item> CAPSICUM = registerWithTab("capsicum",
            () -> new ConsumableItem(foodItem(FoodValues.CAPSICUM.getFoodProperties())));

    public static final Supplier<Item> CAPSICUM_SEEDS = registerWithTab("capsicum_seeds",
            () -> new ItemNameBlockItem(ModBlocks.BUDDING_CAPSICUMS_CROP.get(), new Item.Properties()) {
                @Override
                public void registerBlocks(Map<Block, Item> blockToItemMap, Item item) {
                    super.registerBlocks(blockToItemMap, item);
                    blockToItemMap.put(ModBlocks.CAPSICUMS_CROP.get(), item);
                }
            });

    public static final Supplier<Item> CAPSICUM_SAUCE = registerWithTab("capsicum_sauce",
            () -> new ConsumableItem(bowlFoodItem(FoodValues.CAPSICUM_SAUCE.getFoodProperties())));

    // 炸糕系列
    public static final Supplier<Item> FRIED_CAKE = registerWithTab("fried_cake",
            () -> new ConsumableItem(foodItem(FoodValues.FRIED_CAKE.getFoodProperties())));

    public static final Supplier<Item> FRIED_MUSHROOM = registerWithTab("fried_mushroom",
            () -> new ConsumableItem(foodItem(FoodValues.FRIED_MUSHROOM.getFoodProperties())));

    public static final Supplier<Item> FRIED_STRANGE_MUSHROOM = registerWithTab("fried_strange_mushroom",
            () -> new ConsumableItem(foodItem(FoodValues.FRIED_STRANGE_MUSHROOM.getFoodProperties()), true));

    public static final Supplier<Item> WILD_CAPSICUM = registerWithTab("wild_capsicum",
            () -> new BlockItem(ModBlocks.WILD_CAPSICUMS.get(), basicItem()));

}
