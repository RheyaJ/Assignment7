import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableSumCalculator {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        List<Callable<Integer>> tasks = new ArrayList<>();
        tasks.add(() -> sumRange(1, 100));
        tasks.add(() -> sumRange(101, 200));
        tasks.add(() -> sumRange(201, 300));
        tasks.add(() -> sumRange(301, 400));

        try {
            List<Future<Integer>> results = executor.invokeAll(tasks);

            // Main thread work
            int factorial = factorial(10);
            System.out.println("Main Thread: Factorial(10) = " + factorial);
            printTable(5);

            int grandTotal = factorial;
            for (int i = 0; i < results.size(); i++) {
                int res = results.get(i).get();
                System.out.println("Worker " + (i + 1) + " sum = " + res);
                grandTotal += res;
            }

            System.out.println("\nGrand Total (All sums + factorial): " + grandTotal);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }

    private static int sumRange(int start, int end) {
        int sum = 0;
        for (int i = start; i <= end; i++) sum += i;
        return sum;
    }

    private static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) result *= i;
        return result;
    }

    private static void printTable(int num) {
        System.out.println("\nMultiplication Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", num, i, num * i);
        }
        System.out.println();
    }
}