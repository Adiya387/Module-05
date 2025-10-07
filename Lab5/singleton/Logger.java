package modul05Laba.singleton;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

// Потокобезопасный
public class Logger {
    private static Logger instance;
    private static final Object lock = new Object();

    private String filePath = "log.txt";
    private LogLevel currentLevel = LogLevel.INFO;

    private Logger() { }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null)
                    instance = new Logger();
            }
        }
        return instance;
    }

    public void setLogLevel(LogLevel level) {
        currentLevel = level;
    }

    public void setLogFilePath(String path) {
        filePath = path;
    }

    // Основной метод логирования
    public void log(String message, LogLevel level) {
        if (level.ordinal() < currentLevel.ordinal()) return; // фильтр по уровню
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String line = time + " [" + level + "] " + message;

        synchronized (lock) { // защищаем запись в файл
            try (FileWriter fw = new FileWriter(filePath, true)) {
                fw.write(line + System.lineSeparator());
            } catch (IOException e) {
                System.out.println("Ошибка записи лога: " + e.getMessage());
            }
        }
    }

    // Удобные  методы
    public void info(String msg) { log(msg, LogLevel.INFO); }
    public void warn(String msg) { log(msg, LogLevel.WARNING); }
    public void error(String msg) { log(msg, LogLevel.ERROR); }
}
