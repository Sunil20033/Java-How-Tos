import java.util.LinkedHashSet;

public class LHSet1{
    public static void main(String[] args){
        LinkedHashSet<String> students = new LinkedHashSet<>();
        students.add("Ravi");
        students.add("Hari");
        students.add("Giri");
        students.add("Abhi");
        students.add("Abhi");
        students.add("Koti");
        students.add("Suri");
        System.out.println(students);
    }
}

/*
 Same as HashSet but maintains insertion order
 Uses a linked list + hash table internally
 Slightly slower than HashSet
*/