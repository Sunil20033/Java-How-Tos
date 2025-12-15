
class ShareThreadData{
    private boolean dataAvailable = false;

    public synchronized void produce(){
        try{
            System.out.println("Producing Data....");
            Thread.sleep(1000);
            dataAvailable = true;
            System.out.println("Data Produced. Notify consumer");
            notify();  // wakeup waiting consumer
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public synchronized void consume(){
        System.out.println("Consumer Thread Started....");
        try{
            while(!dataAvailable){
                System.out.println("No Data Yet. keep waiting");
                wait();  // wait for producer to produce data
            }
            System.out.println("Consuming data....");
            dataAvailable = false;
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}


public class InterComm{
    public static void main(String[] args){
        ShareThreadData resource = new ShareThreadData();

        Thread producer = new Thread(()->resource.produce());
        Thread consumer = new Thread(()->resource.consume());
        consumer.start();
        producer.start();
    }
}










/* 
Inter-thread communication in java
==================================
It will allow threads ot communicate with each other mainly when they share resources
It is often used to achieve synchronization 
example
    one thread produces data and another thread consume it

Techniques
=============
=> wait(), notify(), notifyAll() --> from Object class

=> Using Locks and Conditions from java.util.concurrent.locks

=> Using BlockingQueue  --> it is very high level approach


*/