package base;

public class Logger {
    public static void log(String message) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + message);
    }

    public static void sleep(int minSeconds, int maxSeconds) {
        try {
            long duration = (long) (Math.random() * (maxSeconds - minSeconds + 1) + minSeconds) * 1000;
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}