import java.util.Map;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Que5{
    public static void main(String[] args){
        Map<String,Integer> PriorityMap1 = new HashMap<>();
        PriorityMap1.put("banana",3);
        PriorityMap1.put("apple",1);
        PriorityMap1.put("cherry",5);
        PriorityMap1.put("kivi",2);
        PriorityMap1.put("dragon Fruit",4);
        // it is custom compartor : first by length , then alphabetical order
        Comparator<String> custComp = (s1,s2) -> {
            // return Integer.compare(PriorityMap1.get(s1),PriorityMap1.get(s2)); // ascending order
            return Integer.compare(PriorityMap1.get(s2),PriorityMap1.get(s1));  // descending order
        };

        PriorityQueue<String> PQ1 = new PriorityQueue<>(custComp);
        PQ1.addAll(PriorityMap1.keySet());
        System.out.println(PQ1);
        while(!PQ1.isEmpty()){
            String item = PQ1.poll();
            System.out.println("Priority  => "+PriorityMap1.get(item));
        }
        
    }
}

// Priority Map -- Assign numeric priority to each string
// Comparator -- Uses the map to compare strings by their assigned priority
// PriorityQueue --> Orders elements automaticallly according to the comparator
