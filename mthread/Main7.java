
class Counter{
    int cnt = 0;
    synchronized void increment(){
        cnt++;
    }
}

//with syncronization
public class Main7{
    public static void main(String[] args) throws InterruptedException {
        Counter cntObj = new Counter();

        Thread t1 = new Thread(() -> {
            for(int i=0;i<100;i++) cntObj.increment();
        });

        Thread t2 = new Thread(() -> {
            for(int i=0;i<100;i++) cntObj.increment();
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Count = "+cntObj.cnt);
    }
}

//Syncronized method  --> Entire method locked  -> syncronized void increment()
//syncronized block   --> Lock only apart

// static syncronization  class-level block syncronized void method()