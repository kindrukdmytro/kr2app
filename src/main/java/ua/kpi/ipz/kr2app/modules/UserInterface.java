package ua.kpi.ipz.kr2app.modules;

import ua.kpi.ipz.kr2app.event.Event;
import ua.kpi.ipz.kr2app.event.EventListener;
import ua.kpi.ipz.kr2app.event.EventType;

public final class UserInterface implements EventListener {
    @Override
    public void onEvent(Event event) {
        if (event.getType() == EventType.USER_LOGGED_IN) {
            System.out.println("UserInterface. Ласкаво просимо.");
        } else if (event.getType() == EventType.USER_LOGGED_OUT) {
            System.out.println("UserInterface. До побачення.");
        } else if (event.getType() == EventType.ACCESS_DENIED) {
            System.out.println("UserInterface. Доступ заборонено.");
        } else {
            System.out.println("UserInterface. " + event.getMessage());
        }
    }
}
