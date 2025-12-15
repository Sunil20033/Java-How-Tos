import java.util.regex.*;

public class Main9{
    public static void main(String[] args){
        String text = "welcome\nto\njava";
        String re1 = "welcome.*java";
        String re2 = "^welcome$";
        Pattern pattern1 = Pattern.compile(re1,Pattern.DOTALL);
        Pattern pattern2 = Pattern.compile(re2,Pattern.MULTILINE);
        Matcher matcher1 = pattern1.matcher(text);
        Matcher matcher2 = pattern2.matcher(text);
        System.out.println("Dot ALL  "+matcher1.find());
        System.out.println("Multiline  "+matcher2.find());
    }
}


// Multiline


