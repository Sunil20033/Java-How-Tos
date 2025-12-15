import java.util.TreeSet;

public class TreeSet1{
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
    }
}

/*
    Implements the sortedSet interface
    Stores elements in a sorted ascending order 
    Uses a TreeMap internally 
    Does not allow null if at any throws NullPointerException
    Slowr than HashSet but keeps elements sorted

    methods
    =======
    add(E e)
    remove(Object e)
    contains(Object o)
    isEmpty()
    size()
    clear()
    iterator()
*/