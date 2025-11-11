package patterns.singleton;

class DatabaseConnection {
    // Single instance
    private static DatabaseConnection instance;

    // Private constructor
    private DatabaseConnection() {
        System.out.println("Database Connection created...");
    }

    // Simple getConnection method (no synchronization)
    public static DatabaseConnection getConnection() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}

public class SingletonDemo {
    public static void main(String[] args) {

        int n = 3; // Hard-coded: number of times to get DatabaseConnection

        DatabaseConnection firstConn = null;
        for (int i = 1; i <= n; i++) {
            DatabaseConnection conn = DatabaseConnection.getConnection();
            System.out.println("Request " + i + " -> " + conn);
            if (i == 1) firstConn = conn;
        }

        if (firstConn == DatabaseConnection.getConnection())
            System.out.println("✅ Singleton confirmed: Same instance every time.");
    }
}










package singleton.multithreading;

class SimpleSingleton {
    private static SimpleSingleton instance;

    private SimpleSingleton() {
        System.out.println("Singleton instance created");
    }

    // Synchronized method to make it thread-safe (simpler than double-check)
    public static synchronized SimpleSingleton getInstance() {
        if (instance == null) {
            instance = new SimpleSingleton();
        }
        return instance;
    }
}

public class SingletonThreadDemo {
    public static void main(String[] args) {

        Runnable task = () -> {
            SimpleSingleton obj = SimpleSingleton.getInstance();
            System.out.println(Thread.currentThread().getName() + " -> " + obj);
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}














package singleton.pattern;

class LoggerService {
    private static LoggerService instance;

    private LoggerService() { }

    public static LoggerService getInstance() {
        if (instance == null)
            instance = new LoggerService();
        return instance;
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

public class LoggerDemo {
    public static void main(String[] args) {

        LoggerService logger = LoggerService.getInstance();

        // Hard-coded message
        String msg = "System started successfully.";

        logger.log(msg);

        // Check if the same instance is reused
        System.out.println("Same instance reused? " + (logger == LoggerService.getInstance()));
    }
}












