package net.oak.extraelytra.modules;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.oak.extraelytra.KittyInitializer;
import net.oak.extraelytra.module.Module;
import net.oak.extraelytra.events.UpdateListener;
import net.oak.extraelytra.mixin.accessors.PlayerEntityInvoker;

public class BetterElytra extends Module implements UpdateListener {
    public BetterElytra() {
        super("BetterElytra");
    }

    @Override
    public void onEnable() {
        KittyInitializer.LOGGER.info("Enabled BETTER");
        Events.add(UpdateListener.class, this);
    }

    @Override
    public void onDisable() {
        KittyInitializer.LOGGER.info("Disabled BETTER");
        Events.remove(UpdateListener.class, this);
    }

    @Override
    public void onUpdate() {
        if (mc.player != null) {
            PlayerEntity player = mc.player;
            if (!((PlayerEntityInvoker) player).invokeCanGlide()) {
                return;
            }
            if (mc.player.isGliding()) {

                controlHeight();
                controlSpeed();
                return;
            }
        }
    }

    private void controlHeight() {
        Vec3d v = mc.player.getVelocity();

        if (mc.options.jumpKey.isPressed()) {
            mc.player.setVelocity(v.x, v.y + 0.08, v.z);
        } else if (mc.options.sneakKey.isPressed()) {
            mc.player.setVelocity(v.x, v.y - 0.04, v.z);
        }

    }

    private void controlSpeed() {
        float yaw = (float)Math.toRadians(mc.player.getYaw());
        Vec3d forward = new Vec3d(-MathHelper.sin(yaw) * 0.05, 0, MathHelper.cos(yaw)* 0.05);
        Vec3d v = mc.player.getVelocity();
        if (mc.options.forwardKey.isPressed()) {
            mc.player.setVelocity(v.add(forward));
        } else if (mc.options.backKey.isPressed()) {
            mc.player.setVelocity(v.subtract(forward));
        }
    }
}
