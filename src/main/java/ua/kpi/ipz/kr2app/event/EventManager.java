package ua.kpi.ipz.kr2app.event;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class EventManager {
    private static volatile EventManager instance;
    private final List<EventListener> listeners = new CopyOnWriteArrayList<>();

    private EventManager() {
    }

    public static EventManager getInstance() {
        EventManager result = instance;
        if (result == null) {
            synchronized (EventManager.class) {
                result = instance;
                if (result == null) {
                    instance = result = new EventManager();
                }
            }
        }
        return result;
    }

    public void subscribe(EventListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    public void unsubscribe(EventListener listener) {
        listeners.remove(listener);
    }

    public void publish(Event event) {
        for (EventListener listener : listeners) {
            listener.onEvent(event);
        }
    }
}
