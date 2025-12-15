import java.util.ArrayList;
import java.util.Iterator;


public class LList2{
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        //add element
        students.add("Ravi");
        students.add("Hari");
        students.add("Gopi");
        students.add("Suri");
        students.add("Hari");
        students.add("Adi");
        // Iterator<String> descIter = students.descendingIterator();
        // while(descIter.hasNext()){
        //     System.out.println(descIter.next());
        // }
        
        // while(Iter.hasNext()){
        //     System.out.println(Iter.next());
        // }

        Iterator<String>iterator = students.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());            
        }
        
    }
}
