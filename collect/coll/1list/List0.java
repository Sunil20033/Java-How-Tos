import java.util.ArrayList;
import java.util.List;

public class List0{
    public static void main(String[] args){
        System.out.println("Collectins in Java : List");
        List<String> courses = new ArrayList<>();
        courses.add("React");
        courses.add("Next");
        courses.add("Tailwindcss");
        courses.add("TypeScript");
        courses.add("Vercel");
        System.out.println(courses);
        for(String cr:courses){
            System.out.println(cr);
        }
    }
}


/* 
It is belongs to java collection and polymorphism Question

List<String> it is on the left side
1. List is an interface in java --> part of java.util package
2. Using List on the left, you are programming to the interface not the implementation

3. How it is good :
    It will allows felxibility for coding
    Later you can easily change the implementation to LinkedList without changeing the rest of your code

==> new ArrayList<>() available on right side
1. ArrayList is a concreate class that implements the List interface
2. You can not instantiate an interface directly
3. You need a concrete class like ArrayList
4. ArrayList provides the actual implementation 
    dynamic resizing , indexing, iteration ....

Left Side(List<String>) --> abstraction(interface), flexible

RightSize (new ArrayList) --> concrete class , actual object created in memory


*/
