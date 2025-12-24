package ua.kpi.ipz.kr2app.factory;

import ua.kpi.ipz.kr2app.event.Event;
import ua.kpi.ipz.kr2app.event.EventType;

import java.time.Instant;

public final class EventFactory {
    private EventFactory() {
    }

    public static Event create(EventType type) {
        return new Event(type, defaultMessage(type), Instant.now());
    }

    public static Event create(EventType type, String customMessage) {
        String msg = customMessage == null || customMessage.isBlank() ? defaultMessage(type) : customMessage;
        return new Event(type, msg, Instant.now());
    }

    private static String defaultMessage(EventType type) {
        switch (type) {
            case USER_LOGGED_IN:
                return "Користувач увійшов";
            case USER_LOGGED_OUT:
                return "Користувач вийшов";
            case ACCESS_DENIED:
                return "Помилка доступу";
            default:
                return "Подія";
        }
    }
}
