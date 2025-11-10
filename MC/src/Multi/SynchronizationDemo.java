package Multi;

public class SynchronizationDemo {

    private static int counter=0;                 //shared resource

    public static void main(String[] args) {

        Thread one = new Thread(()->{
           for(int i=0;i<5000;i++){
               incrementCounter();
           }
        });

        Thread two = new Thread(()->{
            for(int i=0;i<5000;i++){
                incrementCounter();
            }
        });


        one.start();
        two.start();

        try {
            one.join();
            two.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Counter value : " + counter);

    }

    private synchronized static void incrementCounter(){
        counter++;
    }
}
