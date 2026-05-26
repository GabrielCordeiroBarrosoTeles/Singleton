package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    public enum Level {
        INFO, WARN, ERROR
    }

    private static volatile Logger instance;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String context;

    private Logger(String context) {
        this.context = context;
    }

    public static Logger getInstance(String context) {
        if (instance == null) {                      // 1ª verificação (sem lock)
            synchronized (Logger.class) {
                if (instance == null) {              // 2ª verificação (com lock)
                    instance = new Logger(context);
                }
            }
        }
        return instance;
    }

    public void info(String message) {
        log(Level.INFO, message);
    }

    public void warn(String message) {
        log(Level.WARN, message);
    }

    public void error(String message) {
        log(Level.ERROR, message);
    }

    private void log(Level level, String message) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.printf("[%s] [%s] [%s] %s%n", timestamp, level, context, message);
    }
}
