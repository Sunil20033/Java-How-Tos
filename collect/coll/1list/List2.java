import java.util.ArrayList;
public class List2{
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
        students.set(2,"kumar");
        System.out.println(students);
        System.out.println(students.get(2)); // kumar
        students.remove("hari");
        System.out.println(students);
        System.out.println(students.contains("kumar"));
        System.out.println(students.contains("skumar"));
        System.out.println(students.size());
        System.out.println(students.isEmpty());
        ArrayList<String> courses = new ArrayList<>();       
        System.out.println(courses.isEmpty());
        students.clear();
        System.out.println(students);
    }
}