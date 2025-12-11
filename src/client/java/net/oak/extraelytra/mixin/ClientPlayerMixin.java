package net.oak.extraelytra.mixin;


import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.oak.extraelytra.ExtraElytra;
import net.oak.extraelytra.event.EventManager;
import net.oak.extraelytra.events.UpdateListener.UpdateEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerMixin extends AbstractClientPlayerEntity {

    public ClientPlayerMixin(ExtraElytra client, ClientWorld clientworld_1, GameProfile gameProfile_1) {
        super(clientworld_1, gameProfile_1);
    }


    // onUpdate aka onTick()
    @Inject(at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V",
            ordinal = 0), method = "tick()V")
    private void onTick(CallbackInfo ci)
    {
        EventManager.fire(UpdateEvent.INSTANCE);
    }

}
