
class Counter{
    int cnt = 0;
    void increment(){
        cnt++;
    }
}

//without syncronization
public class Main6{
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