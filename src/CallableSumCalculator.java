import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableSumCalculator {

    public static void main(String[] args) {
        ExecutorService ex = Executors.newFixedThreadPool(2);

        List<Callable<Integer>> t = new ArrayList<>();
        t.add(() -> sumRange(1, 100));
        t.add(() -> sumRange(101, 200));
        t.add(() -> sumRange(201, 300));
        t.add(() -> sumRange(301, 400));

        try {
            List<Future<Integer>> results = ex.invokeAll(t);

            int f = factorial(10);
            System.out.println("Main Thread: Factorial(10) = " + f);
            print(5);

            int gt = f;
            for (int i = 0; i < results.size(); i++) {
                int res = results.get(i).get();
                System.out.println("Worker " + (i + 1) + " sum = " + res);
                gt += res;
            }

            System.out.println("\nGrand Total (All sums + factorial): " + gt);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            ex.shutdown();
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

    private static void print(int num) {
        System.out.println("\nMultiplication Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", num, i, num * i);
        }
        System.out.println();
    }
}