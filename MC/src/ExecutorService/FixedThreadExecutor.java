package ExecutorService;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;

public class FixedThreadExecutor {

    public static void main(String[] args) {
        try (ExecutorService executorService = Executors.newFixedThreadPool(2)) {
            for(int i=0;i<9;i++){
                executorService.execute(new Work(i));
            }
        }

    }
}

class Work implements Runnable{

    private final int workId;

    Work(int workId) {
        this.workId = workId;
    }

    @Override
    public void run() {
        System.out.println("TaskId " + workId + " being executed by Thread " + Thread.currentThread().getName());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
