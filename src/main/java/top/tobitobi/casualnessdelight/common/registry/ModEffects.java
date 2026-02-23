package top.tobitobi.casualnessdelight.common.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.tobitobi.casualnessdelight.CasualnessDelight;
import top.tobitobi.casualnessdelight.common.effect.RottenEffect;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, CasualnessDelight.MODID);

    public static final Holder<MobEffect> ROTTEN = EFFECTS.register("rotten", RottenEffect::new);
}
