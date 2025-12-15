import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Que4{
    public static void main(String[] args){
        // it is custom compartor : first by length , then alphabetical order
        Comparator<String> custComp = (s1,s2) -> {
            int lenCompare = Integer.compare(s1.length(),s2.length());
            if(lenCompare != 0){
                return lenCompare;  // shorter string first
            }else{
                return s1.compareTo(s2); // alphabetical order if length is same
            }
        };
        Queue<String> PQ1 = new PriorityQueue<>(custComp );
        PQ1.offer("banana");
        PQ1.offer("apple");
        PQ1.offer("cherry");
        PQ1.offer("kivi");
        PQ1.offer("dragon Fruit");
        System.out.println(PQ1);
        
        while(!PQ1.isEmpty()){
            System.out.println("Removed => "+PQ1.poll());
        }
        
    }
}


/*
Priority customization
======================
Using comparator while creating the priorityQueue
comparator contains
    return -1 s1 has higher priority
    return 1  s2 has higher priority
    return 0 equal priority
Here we can use any kind custom logic  like giving specific strings higher priority regardless of length

*/