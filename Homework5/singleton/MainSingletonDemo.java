package module05homework.singleton;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MainSingletonDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Проверка Singleton (Одиночка) ===");

        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        System.out.println("Один и тот же объект? " + (config1 == config2));

        config1.setSetting("app.name", "MyApplication");
        config1.setSetting("app.version", "1.0.0");
        config1.setSetting("db.host", "localhost");

        System.out.println("app.name из второго экземпляра: " + config2.getSetting("app.name"));

        config1.saveSettings("config.properties");
        config2.loadSettings("config.properties");


        config2.printAllSettings();

        int threads = 8;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Callable<Integer>> tasks = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            tasks.add(() -> System.identityHashCode(ConfigurationManager.getInstance()));
        }
        List<Future<Integer>> results = pool.invokeAll(tasks);
        pool.shutdown();

        Integer ref = null;
        boolean allSame = true;
        for (Future<Integer> f : results) {
            int id = f.get();
            if (ref == null) ref = id;
            if (!ref.equals(id)) allSame = false;
        }
        System.out.println("Все потоки видят один и тот же экземпляр? " + allSame);

        System.out.println("=== Конец проверки Singleton ===");
    }
}
