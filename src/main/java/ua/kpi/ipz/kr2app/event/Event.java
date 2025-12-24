package ua.kpi.ipz.kr2app.event;

import java.time.Instant;

public final class Event {
    private final EventType type;
    private final String message;
    private final Instant timestamp;

    public Event(EventType type, String message, Instant timestamp) {
        this.type = type;
        this.message = message;
        this.timestamp = timestamp;
    }

    public EventType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return timestamp + " | " + type + " | " + message;
    }
}
