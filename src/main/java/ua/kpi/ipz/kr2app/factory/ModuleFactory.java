package ua.kpi.ipz.kr2app.factory;

import ua.kpi.ipz.kr2app.modules.AuthModule;
import ua.kpi.ipz.kr2app.modules.LoggingModule;
import ua.kpi.ipz.kr2app.modules.UserInterface;

public final class ModuleFactory {
    private ModuleFactory() {
    }

    public static AuthModule createAuthModule() {
        return new AuthModule();
    }

    public static LoggingModule createLoggingModule(String logFilePath) {
        return new LoggingModule(logFilePath);
    }

    public static UserInterface createUserInterface() {
        return new UserInterface();
    }
}
