import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main5{
    public static void main(String[] args){
        // thread pool creatin with 4 threads
        ExecutorService executor = Executors.newFixedThreadPool(6);

        // 6 orders simulations
        for(int i=1;i<=6;i++){
            OrderProcessor order = new OrderProcessor("Orders -- "+i);
            executor.execute(order);
        }
        executor.shutdown();
    }
}

//Processing the above order task
class OrderProcessor implements Runnable{
    private String orderId;
    public OrderProcessor(String orderId){
        this.orderId = orderId;
    }

    @Override
    public void run(){
        System.out.println(orderId+" Started By "+Thread.currentThread().getName());
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            System.out.println(orderId+" -- Interrupted");
        }
        System.out.println(orderId+" Completed By "+Thread.currentThread().getName());
    }
}