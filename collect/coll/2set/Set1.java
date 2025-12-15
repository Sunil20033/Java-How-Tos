import java.util.HashSet;

public class Set1{
    public static void main(String[] args){
        HashSet<String> students = new HashSet<>();
        students.add("Ravi");
        students.add("Hari");
        students.add("Hari");
        students.add("Hari");
        students.add("Giri");
        students.add("Koti");
        students.add("Suri");
        System.out.println(students);
    }
}


/*
what is set?

* A Set in java is a collection that doesnot allow duplicate elements
* It models the mathematical set abstraction 
    => No duplicate elements
    => No guaranted order

Set implementations are part of the java collections framework 
It is available in java.util.Set interface

Collection -- Interface
    Set -- Interface
        HashSet
        LinkedHashSet
        SortedSet -- interface
            TreeSet

HashSet
    stores elements using a hash set
    No inserting order is maintained
    Allows null value
    Fast performance for add, remove, search (O(1) on average)
        O(i) on average - meaning
            constant time complexity : 
                * an operation that takes the same amount of time regardless of the size of the data

            * Usually (on average cases) the operation like add, remove or search can be done in constant time
            * But not always -> in some cases , it may take longer like (O(n))
            * 

*/