package net.oak.extraelytra.mixin.accessors;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;

import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PlayerEntity.class)
public interface PlayerEntityInvoker {
    // Invokes a protected method, canGlide(); Boolean.
    @Invoker("canGlide")
    boolean invokeCanGlide();
}
