package Concurrent;

import java.util.concurrent.Exchanger;

public class ExchangerExample {

    public static void main(String[] args) {
        Exchanger<Integer> exchanger = new Exchanger<>();

        Thread one = new Thread(new FirstThread(exchanger));
        Thread two = new Thread(new SecondThread(exchanger));

        one.start();
        two.start();
    }

}

class FirstThread implements Runnable{
    private final Exchanger<Integer> exchanger;

    FirstThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        int datatoSend=10;
        System.out.println("First Thread sending data: " + datatoSend);

        try {
            Integer receivedData = exchanger.exchange(datatoSend);
            System.out.println("First Thread received data: " + receivedData);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

}

class SecondThread implements Runnable{

    private final Exchanger<Integer> exchanger;

    SecondThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            int datatoSend=20;
            System.out.println("Second Thread sending data: " + datatoSend);
            Integer receivedData = exchanger.exchange(datatoSend);
            System.out.println("Second Thread received data: " + receivedData);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}