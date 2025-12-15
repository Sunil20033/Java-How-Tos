import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Thread1 extends Thread{
    public void run(){
        System.out.println("Thread One Running");
    }
}

new Thread1().start();

class Runnable1 implements Runnable{
    public void run(){
        System.out.println("Runnable1 Thread is Running");
    }
}

new Thread(new Runnable1()).start();



ExecutorService executor = Executors.newFixedThreadPool(2);
executor.execute(() -> System.out.println("By the Executor Service"));
executor.shutdown();

