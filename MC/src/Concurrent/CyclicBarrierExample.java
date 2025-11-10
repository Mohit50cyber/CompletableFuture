package Concurrent;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {

    private static final int NUM_TOURISTS = 5;
    private static final int NUM_STAGES = 3;
    private static final CyclicBarrier cyclicBarrier = new CyclicBarrier(NUM_TOURISTS, () -> {
        System.out.println("All tourists have arrived at the stage. Proceeding to the next stage...\n");
    });

    public static void main(String[] args) {

        for (int i = 1; i <= NUM_TOURISTS; i++) {
            Thread touristThread = new Thread(new Tourist(i));
            touristThread.start();
        }
    }

    static class Tourist implements Runnable {
        private final int touristId;

        Tourist(int touristId) {
            this.touristId = touristId;
        }


        @Override
        public void run() {
            for (int i=0;i<NUM_STAGES;i++){
                try {
                    Thread.sleep(1000); // Simulate time taken to reach the stage
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Tourists " + touristId + " arrived at stage " + (i + 1));

                try {
                    cyclicBarrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
