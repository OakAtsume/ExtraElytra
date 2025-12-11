package net.oak.extraelytra.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.oak.extraelytra.event.EventManager;
import net.oak.extraelytra.events.PlayerAttackEntityListener.PlayerAttackEntityEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {

    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(at = @At("HEAD"),
            method = "attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V")
    private void onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci)
    {
        if (player != client.player) {
            return;
        }
        EventManager.fire(new PlayerAttackEntityEvent(target));
    }
}
