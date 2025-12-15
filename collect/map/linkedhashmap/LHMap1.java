import java.util.LinkedHashMap;
import java.util.Map;

public class LHMap1{
    public static void main(String[] args){
        Map<Integer,String> students = new LinkedHashMap<>();

        students.put(1005,"Kumar");
        students.put(1004,"Varma");
        students.put(1006,"Suresh");
        students.put(1002,"Hari");
        students.put(1001,"Somesh");
        students.put(1003,"Ramesh");

        System.out.println("Students Information ");
        for(Map.Entry<Integer,String> entry : students.entrySet()) {
            System.out.println("Student ID = "+entry.getKey() + " Student Name : "+entry.getValue());
        }
    }
}

