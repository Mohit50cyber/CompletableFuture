package completFuture;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class CompletableF {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<List<Integer>> future = executorService.submit(() -> {
            System.out.println("Thread " + Thread.currentThread().getName());
            delay(1);
            return Arrays.asList(1, 2, 3, 4, 5);
        });

        List<Integer> list = future.get(); // we cannot combine multiple future threads together
        System.out.println(list);

        CompletableFuture<String> completableFuture = new CompletableFuture<>();
        completableFuture.get();
        completableFuture.complete("Hello");


    }

    public static void delay(int min){
        try{
            TimeUnit.MINUTES.sleep(min);
        }catch (InterruptedException ex){
            ex.printStackTrace();
        }
    };
}
