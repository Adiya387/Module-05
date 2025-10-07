package module05Prac.singletonadv;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class Logger {
    private Logger() { }

    private static class Holder {
        private static final Logger INSTANCE = new Logger();
    }

    public static Logger getInstance() {
        return Holder.INSTANCE;
    }

    //  Настройки
    private volatile LogLevel minLevel = LogLevel.INFO;
    private volatile Path logPath = Paths.get("logs/app.log");

    public void setLogLevel(LogLevel level) {
        if (level != null) minLevel = level;
    }

    public void setLogFilePath(String path) {
        if (path == null || path.isBlank()) return;
        Path p = Paths.get(path);
        try {
            Path parent = p.getParent();
            if (parent != null) Files.createDirectories(parent);
        } catch (IOException ignored) {}
        logPath = p;
    }


    public void loadConfig(String jsonPath) {
        try {
            String text = Files.readString(Paths.get(jsonPath));
            String lvl = extractJsonValue(text, "level");
            String file = extractJsonValue(text, "file");
            if (lvl != null) setLogLevel(LogLevel.valueOf(lvl.trim().toUpperCase()));
            if (file != null) setLogFilePath(file.trim());
        } catch (Exception e) {
            System.err.println("Не удалось загрузить конфиг: " + e.getMessage());
        }
    }


    private String extractJsonValue(String json, String key) {
        String qKey = "\"" + key + "\"";
        int i = json.indexOf(qKey);
        if (i < 0) return null;
        int colon = json.indexOf(':', i + qKey.length());
        if (colon < 0) return null;
        int firstQuote = json.indexOf('"', colon + 1);
        if (firstQuote < 0) return null;
        int secondQuote = json.indexOf('"', firstQuote + 1);
        if (secondQuote < 0) return null;
        return json.substring(firstQuote + 1, secondQuote);
    }

    public void log(String message, LogLevel level) {
        if (level == null) level = LogLevel.INFO;
        if (level.ordinal() < minLevel.ordinal()) return;

        String ts = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date());
        String line = ts + " [" + level + "] " + message + System.lineSeparator();

        synchronized (Logger.class) { // синхронизируем запись
            try (FileWriter fw = new FileWriter(ensureFile(logPath), true)) {
                fw.write(line);
            } catch (IOException e) {
                System.err.println("Ошибка записи лога: " + e.getMessage());
            }
        }
    }

    public void info(String m)  { log(m, LogLevel.INFO); }
    public void warn(String m)  { log(m, LogLevel.WARNING); }
    public void error(String m) { log(m, LogLevel.ERROR); }

    private File ensureFile(Path p) throws IOException {
        if (!Files.exists(p)) {
            Path parent = p.getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.createFile(p);
        }
        return p.toFile();
    }

    public String getAbsoluteLogPath() {
        try { return logPath.toAbsolutePath().toString(); }
        catch (Exception e) { return logPath.toString(); }
    }
}
