package net.oak.extraelytra.events;

import java.util.ArrayList;

import net.oak.extraelytra.event.Event;
import net.oak.extraelytra.event.Listener;

public interface UpdateListener extends Listener {
    void onUpdate();
    class UpdateEvent extends Event<UpdateListener>
    {
        public static final UpdateEvent INSTANCE = new UpdateEvent();

        @Override
        public void fire(ArrayList<UpdateListener> listeners)
        {
            for(UpdateListener listener : listeners)
                listener.onUpdate();
        }

        @Override
        public Class<UpdateListener> getListenerType()
        {
            return UpdateListener.class;
        }
    }
}
