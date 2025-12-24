package ua.kpi.ipz.kr2app.modules;

import ua.kpi.ipz.kr2app.event.Event;
import ua.kpi.ipz.kr2app.event.EventListener;
import ua.kpi.ipz.kr2app.event.EventManager;
import ua.kpi.ipz.kr2app.event.EventType;
import ua.kpi.ipz.kr2app.factory.EventFactory;

public final class AuthModule implements EventListener {
    private final EventManager eventManager = EventManager.getInstance();

    public void login() {
        System.out.println("AuthModule. Користувач авторизувався.");
        eventManager.publish(EventFactory.create(EventType.USER_LOGGED_IN));
    }

    public void logout() {
        System.out.println("AuthModule. Користувач вийшов із системи.");
        eventManager.publish(EventFactory.create(EventType.USER_LOGGED_OUT));
    }

    public void accessDenied() {
        System.out.println("AuthModule. Помилка доступу.");
        eventManager.publish(EventFactory.create(EventType.ACCESS_DENIED));
    }

    @Override
    public void onEvent(Event event) {
        System.out.println("AuthModule отримав подію: " + event.getType());
    }
}
