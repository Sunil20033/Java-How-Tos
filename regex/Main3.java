import java.util.Scanner;
import java.util.regex.*;

public class Main3{
    public static void main(String[] args){
        // Identify Groups inside Pattern of email address
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter something here = "); // khraju@zohomail.in
        String str1 = sc.nextLine();
        String pat = "(?<username>[a-z][a-z0-9._-]{2,24})@(?<domain>[a-z]{3,10})[.](?<tld>[a-z]{2,4})";
        Pattern patObj = Pattern.compile(pat); // define regular expression
        Matcher matchobj = patObj.matcher(str1); // performs matching operations on a character sequence using a pattern
        if(matchobj.matches()){
            System.out.println("Matched");
            System.out.println(matchobj.group(0));
            System.out.println(matchobj.group(1));
            System.out.println(matchobj.group(2));
            System.out.println(matchobj.group(3));
            System.out.println("User Name = "+matchobj.group("username"));
            System.out.println("Domain = "+matchobj.group("domain"));
            System.out.println("TLD = "+matchobj.group("tld"));
        } else {
            System.out.println("\nNot Matched");
        }
    }
}