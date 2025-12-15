import java.util.concurrent.locks.*;

class ShareThreadData{
    private boolean dataReady = false;
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();

    public void produce(){
        lock.lock();
        try{
            System.out.println("Producer producing...");
            Thread.sleep(1000);
            dataReady = true;
            condition.signal(); // signal waiting consumer
        }catch(InterruptedException e){
            e.printStackTrace();
        }finally{
            lock.unlock();
        }
    }

    public void consume(){
        lock.lock();
        try{
            while(!dataReady){
                System.out.println("Consumer Waiting...");
                condition.await();  // wait for producer
            }
            System.out.println("Consumer consuming...");
            dataReady = false;
        }catch(InterruptedException e){
            e.printStackTrace();
        }finally{
            lock.unlock();
        }
    }
}

public class InterComm2{
    public static void main(String[] args){
        ShareThreadData resource = new ShareThreadData();
        new Thread(resource::consume).start();
        new Thread(resource::produce).start();

    }
}
