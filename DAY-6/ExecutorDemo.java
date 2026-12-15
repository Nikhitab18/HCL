import java.util.concurrent.*;

public class ExecutorDemo {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            Thread.sleep(2000);
            return 100;
        };

        Future<Integer> result = executor.submit(task);

        System.out.println("Is Done: " + result.isDone());

        System.out.println("Result: " + result.get());

        System.out.println("Is Done: " + result.isDone());

        System.out.println("Is Cancelled: " + result.isCancelled());

        executor.shutdown();
    }
}