package net.oak.extraelytra.event;

import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.oak.extraelytra.ExtraElytra;

import java.util.*;

public final class EventManager {
    private final ExtraElytra kitty;
    private final HashMap<Class<? extends Listener>, ArrayList<? extends Listener>> listenerMap =
            new HashMap<>();

    public EventManager(ExtraElytra kitty) {
        this.kitty = kitty;
    }

    public static <L extends Listener, E extends Event<L>> void fire(E event) {
        EventManager eventManager = ExtraElytra.INSTANCE.getEventManager();
        if (eventManager == null) {
            return;
        }
        eventManager.fireImpl(event);
    }

    public <L extends Listener, E extends Event<L>> void fireImpl(E event) {
        if (!kitty.isEnabled()) {
            return;
        }
        try {
            Class<L> type = event.getListenerType();
            @SuppressWarnings("unchecked")
            ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);

            if (listeners == null || listeners.isEmpty()) {
                return;
            }
            ArrayList<L> listener2 = new ArrayList<>(listeners);
            listener2.removeIf(Objects::isNull);
            event.fire(listener2);
        } catch (Throwable e) {
            e.printStackTrace();
            CrashReport report = CrashReport.create(e, "Firing Event");
            CrashReportSection section = report.addElement("Affected Event:");
            section.add("Event Class", () -> event.getClass().getName());

            throw new CrashException(report);
        }
    }


    public <L extends Listener> void add(Class<L> type, L listener)
    {
        try
        {
            @SuppressWarnings("unchecked")
            ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);

            if(listeners == null)
            {
                listeners = new ArrayList<>(Collections.singletonList(listener));
                listenerMap.put(type, listeners);
                return;
            }

            listeners.add(listener);

        }catch(Throwable e)
        {
            e.printStackTrace();
            CrashReport report =
                    CrashReport.create(e, "Adding event listener");
            CrashReportSection section = report.addElement("Affected listener");
            section.add("Listener type", () -> type.getName());
            section.add("Listener class", () -> listener.getClass().getName());

            throw new CrashException(report);
        }
    }

    public <L extends Listener> void remove(Class<L> type, L listener)
    {
        try
        {
            @SuppressWarnings("unchecked")
            ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);

            if(listeners != null)
                listeners.remove(listener);

        }catch(Throwable e)
        {
            e.printStackTrace();

            CrashReport report =
                    CrashReport.create(e, "Removing event listener");
            CrashReportSection section = report.addElement("Affected listener");
            section.add("Listener type", () -> type.getName());
            section.add("Listener class", () -> listener.getClass().getName());

            throw new CrashException(report);
        }
    }

}
