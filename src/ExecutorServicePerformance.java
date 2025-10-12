import java.util.Random;
import java.util.concurrent.*;

public class ExecutorServicePerformance {

    public static void main(String[] args) {
        processing();
    }

    public static void processing() {
        ExecutorService fixed = Executors.newFixedThreadPool(4);
        ExecutorService cached = Executors.newCachedThreadPool();
        ExecutorService single = Executors.newSingleThreadExecutor();

        test("Fixed Thread Pool", fixed);
        test("Cached Thread Pool", cached);
        test("Single Thread Pool", single);
    }

    private static void test(String name, ExecutorService ex) {
        Random r = new Random();
        long start = System.currentTimeMillis();

        for (int i = 1; i <= 8; i++) {
            int taskId = i;
            ex.submit(() -> {
                try {
                    int sleep = 500 + r.nextInt(1500);
                    System.out.printf("[%s] Task %d sleeping %d ms%n", name, taskId, sleep);
                    Thread.sleep(sleep);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Task interrupted: " + e.getMessage());
                }
            });
        }

        ex.shutdown();
        try {
            if (!ex.awaitTermination(10, TimeUnit.SECONDS)) {
                ex.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Termination interrupted: " + e.getMessage());
        }

        long end = System.currentTimeMillis();
        System.out.printf("%s completed in %d ms%n%n", name, (end - start));
    }
}