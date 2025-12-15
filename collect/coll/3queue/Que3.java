import java.util.Queue;
import java.util.PriorityQueue;

public class Que3{
    public static void main(String[] args){
        Queue<Integer> PQ1 = new PriorityQueue<>();
        PQ1.offer(40);
        PQ1.offer(30);
        PQ1.offer(20);
        PQ1.offer(50);
        PQ1.offer(10);
        System.out.println(PQ1);
        
        while(!PQ1.isEmpty()){
            System.out.println("Removed => "+PQ1.poll());
        }
        
    }
}