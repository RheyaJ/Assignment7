import java.util.concurrent.*;

public class ThreadPoolExecutorDemo {

    public static void main(String[] args) {
        ThreadPoolExecutor ex = new ThreadPoolExecutor(
                2, 4, 60L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<Runnable>()
        );

        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            ex.submit(() -> {
                System.out.println("Executing Task " + taskId + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            System.out.println("After submitting Task " + taskId + ", Pool size: " + ex.getPoolSize());
        }

        new Thread(() -> {
            while (!ex.isTerminated()) {
                System.out.println("Active Threads: " + ex.getActiveCount());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }).start();

        ex.shutdown();
    }
}
