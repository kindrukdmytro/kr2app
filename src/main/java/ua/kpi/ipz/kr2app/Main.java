package ua.kpi.ipz.kr2app;

import ua.kpi.ipz.kr2app.event.EventManager;
import ua.kpi.ipz.kr2app.factory.ModuleFactory;
import ua.kpi.ipz.kr2app.modules.AuthModule;
import ua.kpi.ipz.kr2app.modules.LoggingModule;
import ua.kpi.ipz.kr2app.modules.UserInterface;

public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        AuthModule auth = ModuleFactory.createAuthModule();
        LoggingModule logging = ModuleFactory.createLoggingModule("logs/app.log");
        UserInterface ui = ModuleFactory.createUserInterface();

        manager.subscribe(auth);
        manager.subscribe(logging);
        manager.subscribe(ui);

        auth.login();
        auth.accessDenied();
        auth.logout();
    }
}
