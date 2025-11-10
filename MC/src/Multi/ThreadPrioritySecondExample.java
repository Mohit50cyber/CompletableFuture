package Multi;

public class ThreadPrioritySecondExample {

    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName() + " Hi.....");

        Thread one = new Thread(()->{
            System.out.println("Thread one says Hi as well ....");
        });

        one.setPriority(Thread.MAX_PRIORITY);
        one.start();

    }
}
