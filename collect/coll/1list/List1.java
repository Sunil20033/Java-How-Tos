import java.util.ArrayList;

public class List1{
    public static void main(String[] args){
        System.out.println("Collectins in Java : List");
        ArrayList<String> students = new ArrayList<>();
        students.add("ravi");
        students.add("ramu");
        students.add("raghu");
        students.add("hari");
        students.add("suri");
        System.out.println(students);
        for(String student:students){
            System.out.print(student+"\n");
        }
    }
}













/*
List is interface
it is ordered
it will allow duplicates
This interface implements
    1. Array List
        methods
            add,add(index,element),set(index,element),get(index),remove(element),contains,isEmpty,clear()
    2. Linked List
    3. Vector
    4. Stack 

*/ 