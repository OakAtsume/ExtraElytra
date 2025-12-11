package net.oak.extraelytra.events;

import java.util.ArrayList;

import net.minecraft.entity.Entity;
import net.oak.extraelytra.event.Event;
import net.oak.extraelytra.event.Listener;

public interface PlayerAttackEntityListener extends Listener {
    void onPlayerAttackEntity(Entity target);

    class PlayerAttackEntityEvent extends Event<PlayerAttackEntityListener>
    {
        private final Entity target;
//        public static final PlayerAttackEntityEvent INSTANCE = new PlayerAttackEntityEvent();

        public PlayerAttackEntityEvent(Entity target) {
            this.target = target;
        }

        @Override
        public void fire(ArrayList<PlayerAttackEntityListener> listeners)
        {
            for(PlayerAttackEntityListener listener : listeners) {
                listener.onPlayerAttackEntity(target);
            }
        }

        @Override
        public Class<PlayerAttackEntityListener> getListenerType()
        {
            return PlayerAttackEntityListener.class;
        }
    }
}
