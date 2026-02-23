package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;

import java.util.function.Supplier;

public class ModCreativeTabs
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CasualnessDelight.MODID);

    public static final Supplier<CreativeModeTab> TAB_FARMERS_DELIGHT = CREATIVE_TABS.register(CasualnessDelight.MODID,
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.casualnessdelight"))
                    .icon(() -> new ItemStack(ModBlocks.STARGAZY_PIE.get()))
                    .displayItems((parameters, output) -> ModItems.CREATIVE_TAB_ITEMS.forEach((item) -> output.accept(item.get())))
                    .build());
}