package ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {

    public static void main(String[] args) {

        try (ExecutorService executorService = Executors.newCachedThreadPool()) {
            for (int i=0;i<5;i++){
                executorService.execute(new Qwerty(i));
            }
        }
    }
}

class Qwerty implements Runnable{

    private final int taskId;

    Qwerty(int taskId) {
        this.taskId = taskId;
    }


    @Override
    public void run() {
        System.out.println("Task with id.." + taskId + " being executed by Thread " + Thread.currentThread().getName());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}