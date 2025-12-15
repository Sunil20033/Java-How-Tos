import java.util.Scanner;

class InvalidCourseException extends Exception{
    public InvalidCourseException(String msg){
        super(msg);
    }
}

public class Main11{
    public static void main(String[] args){
        String[] courses = {"python","java","react","spring","fastapi","jdbc"};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Course Name = ");
        String course = sc.nextLine().toLowerCase();
        boolean crStatus = false;
        for(String cr:courses){
            if(cr.equals(course)){
                crStatus = true;
                break;
            }
        }
        try{
            if(!crStatus){
                throw new InvalidCourseException("Given Course Not Found");
            }else{
                System.out.println("Thaks for joining "+course+" course");
            }
        }catch(InvalidCourseException e){
            System.out.println(e.getMessage());
        }finally{
            sc.close();
        }
    }
}