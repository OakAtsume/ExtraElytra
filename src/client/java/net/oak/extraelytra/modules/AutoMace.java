package net.oak.extraelytra.modules;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.oak.extraelytra.KittyInitializer;
import net.oak.extraelytra.events.PlayerAttackEntityListener;
import net.oak.extraelytra.module.Module;
import net.oak.extraelytra.events.UpdateListener;
import net.oak.extraelytra.mixin.accessors.PlayerEntityInvoker;

public class AutoMace extends Module implements PlayerAttackEntityListener {
    public AutoMace() {
        super("AutoMace");
    }

    @Override
    public void onEnable()
    {
        Events.add(PlayerAttackEntityListener.class, this);
    }

    @Override
    public void onDisable()
    {
        Events.remove(PlayerAttackEntityListener.class, this);
    }

    @Override
    public void onPlayerAttackEntity(Entity target) {
        if(mc.crosshairTarget == null
                || mc.crosshairTarget.getType() != HitResult.Type.ENTITY)
            return;

        if(!mc.player.getMainHandStack().isOf(Items.MACE))
            return;
        for(int i = 0; i < 4; i++)
            sendFakeY(0);
        sendFakeY(Math.sqrt(500));
        sendFakeY(0);
    }
    private void sendFakeY(double offset)
    {
        mc.player.networkHandler.sendPacket(
                new PlayerMoveC2SPacket.PositionAndOnGround(mc.player.getX(), mc.player.getY() + offset,
                        mc.player.getZ(), false, mc.player.horizontalCollision));
    }
}
