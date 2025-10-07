package module05Prac.singletonadv;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class LogReader {
    private final Path path;

    public LogReader(String filePath) {
        this.path = Paths.get(filePath);
    }

    public List<String> readAll() {
        try { return Files.readAllLines(path); }
        catch (IOException e) { return List.of("Ошибка чтения: " + e.getMessage()); }
    }

    public List<String> readFiltered(LogLevel minLevel) {
        String[] levels = {"INFO","WARNING","ERROR"};
        int minIdx = minLevel.ordinal();
        try {
            return Files.readAllLines(path).stream()
                    .filter(line -> {
                        for (int i = minIdx; i < levels.length; i++) {
                            if (line.contains("[" + levels[i] + "]")) return true;
                        }
                        return false;
                    })
                    .collect(Collectors.toList());
        } catch (IOException e) {
            return List.of("Ошибка чтения: " + e.getMessage());
        }
    }
}
