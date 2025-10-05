import java.util.Arrays;
import java.util.Random;

class DataLoader extends Thread {
    int[] data = new int[10];

    @Override
    public void run() {
        System.out.println("DataLoader: Starting...");
        try {
            Random rand = new Random();
            for (int i = 0; i < data.length; i++) {
                data[i] = rand.nextInt(100) + 1;
            }
            Thread.sleep(2000);
            System.out.println("DataLoader: Completed. Data = " + Arrays.toString(data));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class DataProcessor extends Thread {
    DataLoader loader;
    int[] processedData;

    DataProcessor(DataLoader loader) {
        this.loader = loader;
    }

    @Override
    public void run() {
        System.out.println("DataProcessor: Waiting for loader...");
        try {
            loader.join();
            processedData = Arrays.stream(loader.data).map(n -> n * 2).toArray();
            Thread.sleep(1000);
            System.out.println("DataProcessor: Completed. Processed Data = " + Arrays.toString(processedData));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class DataSaver extends Thread {
    DataProcessor processor;

    DataSaver(DataProcessor processor) {
        this.processor = processor;
    }

    @Override
    public void run() {
        System.out.println("DataSaver: Waiting for processor...");
        try {
            processor.join();
            int sum = Arrays.stream(processor.processedData).sum();
            double avg = sum / (double) processor.processedData.length;
            System.out.println("DataSaver: Completed. Sum = " + sum + ", Avg = " + avg);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class ThreadCollaborationJoin {
    public static void main(String[] args) throws InterruptedException {
        DataLoader loader = new DataLoader();
        DataProcessor processor = new DataProcessor(loader);
        DataSaver saver = new DataSaver(processor);

        loader.start();
        processor.start();
        saver.start();

        saver.join();
        System.out.println("\nMain Thread: All stages completed successfully.");
    }
}

