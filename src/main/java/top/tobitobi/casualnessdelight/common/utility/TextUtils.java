package top.tobitobi.casualnessdelight.common.utility;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import vectorwing.farmersdelight.FarmersDelight;

/**
 * Util for obtaining and formatting ITextComponents for use across the mod.
 */

public class TextUtils
{

    public static MutableComponent getTranslation(String key, Object... args) {
        return Component.translatable(CasualnessDelight.MODID + "." + key, args);
    }

}