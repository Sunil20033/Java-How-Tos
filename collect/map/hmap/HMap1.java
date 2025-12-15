import java.util.TreeMap;
import java.util.Map;
import java.util.Scanner;

public class HMap1{
    public static void main(String[] args){

        Map<Integer,String> courses = new TreeMap<>();
        courses.put(5,"Data Science");
        courses.put(4,"Python");
        courses.put(6,"Machine Learning");
        courses.put(2,"Generative AI");
        courses.put(1,"Deep Learning");
        courses.put(3,"Agentic AI");

        System.out.println("courses Information => "+courses.get(1));

        System.out.println("Courses Sorted By ID ");
        for(Map.Entry<Integer,String> entry : courses.entrySet()) {
            System.out.println("course ID = "+entry.getKey() + " course Name "+entry.getValue());
        }

        if(courses.containsKey(1)){
            System.out.println("Given Course ID Existed");
        }else{
            System.out.println("Given Course ID Not Existed");
        }

        if(courses.containsValue("Generative AI")){
            System.out.println("course Existed");
        }else{
            System.out.println("course Not Existed");
        }

        System.out.println("Total courses "+courses.size());


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Course ID = ");
        int cid = sc.nextInt();
        if(courses.containsKey(cid)){
            System.out.println("Given Course ID Existed");
            System.out.println("courses Information => "+courses.get(cid));
        }else{
            System.out.println("Given Course ID Not Existed");
        }
    }
}