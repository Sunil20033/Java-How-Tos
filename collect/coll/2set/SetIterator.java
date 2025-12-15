import java.util.TreeSet;
import java.util.Iterator;

public class SetIterator{
    public static void main(String[] args){
        TreeSet<Integer> sids = new TreeSet<>();
        sids.add(107);
        sids.add(102);
        sids.add(105);
        sids.add(104);
        sids.add(103);
        sids.add(106);
        sids.add(101);
        System.out.println(sids);
        Iterator<Integer> iter1 = sids.iterator();
        while(iter1.hasNext()){
            System.out.println(iter1.next());
        }
        System.out.println("**********************");
        while(iter1.hasNext()){
            System.out.println(iter1.next());
        }
        System.out.println("**********************");
    }
}