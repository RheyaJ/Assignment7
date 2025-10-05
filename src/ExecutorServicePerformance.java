import java.util.Random;
import java.util.concurrent.*;

public class ExecutorServicePerformance {

    public static void main(String[] args) {
        simulateTaskProcessing();
    }

    public static void simulateTaskProcessing() {
        ExecutorService fixedPool = Executors.newFixedThreadPool(4);
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        ExecutorService singlePool = Executors.newSingleThreadExecutor();

        testPool("Fixed Thread Pool", fixedPool);
        testPool("Cached Thread Pool", cachedPool);
        testPool("Single Thread Pool", singlePool);
    }

    private static void testPool(String name, ExecutorService executor) {
        Random random = new Random();
        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= 8; i++) {
            int taskId = i;
            executor.submit(() -> {
                try {
                    int sleep = 500 + random.nextInt(1500);
                    System.out.printf("[%s] Task %d sleeping %d ms%n", name, taskId, sleep);
                    Thread.sleep(sleep);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Task interrupted: " + e.getMessage());
                }
            });
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Termination interrupted: " + e.getMessage());
        }

        long endTime = System.currentTimeMillis();
        System.out.printf("%s completed in %d ms%n%n", name, (endTime - startTime));
    }
}