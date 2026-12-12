package net.poisiniously.smithy.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {
    public static final FoodComponent ROSE_GOLD_APPLE = (new FoodComponent.Builder())
            .nutrition(3)
            .saturationModifier(1.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 60, 1), 1.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 1800, 0), 1.0F)
            .alwaysEdible()
            .build();
}
