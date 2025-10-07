package modul05Laba.singleton;

public class MainSingleton {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.setLogFilePath("logs.txt");
        logger.setLogLevel(LogLevel.INFO);

        logger.info("Программа запущена");
        logger.warn("Может возникнуть предупреждение");
        logger.error("Произошла ошибка!");


        for (int i = 0; i < 7; i++) {
            int threadNum = i;
            new Thread(() -> {
                Logger log = Logger.getInstance();
                log.info("Поток " + threadNum + " пишет лог");
            }).start();
        }

        System.out.println("Логи записаны в файл logs.txt");
    }
}
