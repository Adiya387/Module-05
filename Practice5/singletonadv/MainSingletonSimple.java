package module05Prac.singletonadv;

import java.util.concurrent.CountDownLatch;

public class MainSingletonSimple {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Working dir: " + System.getProperty("user.dir"));

        Logger logger = Logger.getInstance();
        try {
            java.nio.file.Files.writeString(java.nio.file.Paths.get("logs/app.log"), "");
            System.out.println("Файл логов очищен перед новым запуском.");
        } catch (Exception e) {
            System.out.println("Не удалось очистить лог: " + e.getMessage());
        }

        logger.loadConfig("src/config/logger.json");


        logger.info("Старт приложения");
        logger.warn("Предупреждение: тестовое сообщение");
        logger.error("Ошибка: тестовое сообщение");

        // многопоточность
        int threads = 6;
        CountDownLatch latch = new CountDownLatch(threads);
        for (int i = 0; i < threads; i++) {
            final int n = i;
            new Thread(() -> {
                Logger log = Logger.getInstance(); // тот же единственный экземпляр
                if (n % 3 == 0) log.error("[T" + n + "] ошибка");
                else if (n % 2 == 0) log.warn("[T" + n + "] предупреждение");
                else log.info("[T" + n + "] информация");
                latch.countDown();
            }, "t-" + i).start();
        }
        latch.await();

        // читаем
        String logFile = logger.getAbsoluteLogPath();
        LogReader reader = new LogReader(logFile);

        System.out.println("=== ПЕРВЫЕ СТРОКИ (ВСЕ УРОВНИ) ===");
        reader.readAll().stream().limit(8).forEach(System.out::println);

        System.out.println("=== WARNING и ERROR ===");
        reader.readFiltered(LogLevel.WARNING).stream().limit(8).forEach(System.out::println);

        System.out.println("Готово. Логи: " + logFile);
    }
}
