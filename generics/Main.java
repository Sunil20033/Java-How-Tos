//Own Generic Class
class Course<C>{
    private C value;

    public void set(C value){
        this.value = value;
    }

    public C get(){
        return value;
    }
}

public class Main{
    public static void main(String[] args){
        Course<String> beginerCourses = new Course<>();
        beginerCourses.set("JavaScript");
        beginerCourses.set("Java");
        beginerCourses.set("React");
        beginerCourses.set("Python");
        System.out.println(beginerCourses.get());

        Course<String> masterCourses = new Course<>();
        masterCourses.set("Python Fullstack");
        masterCourses.set("Java Fullstack");
        masterCourses.set("MERN Fullstack");
        masterCourses.set("AI Fullstack");
        System.out.println(masterCourses.get());
    }
}