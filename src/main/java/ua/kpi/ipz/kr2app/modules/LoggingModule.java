package ua.kpi.ipz.kr2app.modules;

import ua.kpi.ipz.kr2app.event.Event;
import ua.kpi.ipz.kr2app.event.EventListener;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class LoggingModule implements EventListener {
    private final Path logFile;

    public LoggingModule(String logFilePath) {
        this.logFile = Path.of(logFilePath == null || logFilePath.isBlank() ? "app.log" : logFilePath);
        try {
            Path parent = logFile.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            if (!Files.exists(logFile)) {
                Files.createFile(logFile);
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public void onEvent(Event event) {
        String line = event.toString() + System.lineSeparator();
        try {
            Files.writeString(logFile, line, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("LoggingModule. Не вдалося записати у лог: " + e.getMessage());
        }
        System.out.println("LoggingModule. Записано у лог: " + event.getType());
    }
}
