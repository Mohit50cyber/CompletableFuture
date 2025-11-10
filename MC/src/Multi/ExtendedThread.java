package Multi;

public class ExtendedThread {

    public static void main(String[] args) {

        Thread one = new ThreadA();
        Thread two = new ThreadB();

        one.start();
        two.start();
    }
}

class ThreadA extends Thread{

    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Thread A : " + i);
        }
    }
}

class ThreadB extends Thread{

    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Thread B : " + i);
        }
    }
}