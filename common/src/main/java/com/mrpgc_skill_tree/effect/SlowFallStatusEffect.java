package com.mrpgc_skill_tree.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class SlowFallStatusEffect extends StatusEffect {
    protected SlowFallStatusEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    // Vanilla slow falling counts as beneficial, so spells never apply it to enemies directly.
    @Override
    public void onApplied(LivingEntity entity, int amplifier) {
        super.onApplied(entity, amplifier);
        var applied = entity.getStatusEffect(MrpgSkillEffects.SLOW_FALL.entry);
        if (applied != null) {
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, applied.getDuration(), 0, false, false, false));
        }
    }
}
