import java.util.Scanner;
import java.util.regex.*;

public class Main2{
    public static void main(String[] args){
        // identify groups inside pattern
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter something here = "); // 567-543-5678
        String str1 = sc.nextLine();
        String pat = "(?<state>\\d{3})-(?<exchange>\\d{3})-(?<phone>\\d{4})";
        Pattern patObj = Pattern.compile(pat);
        Matcher matchobj = patObj.matcher(str1);
        if(matchobj.matches()){
            System.out.println("Matched");
            System.out.println(matchobj.group(0));
            System.out.println(matchobj.group(1));
            System.out.println(matchobj.group(2));
            System.out.println(matchobj.group(3));
            System.out.println("State = "+matchobj.group("state"));
            System.out.println("Exchange = "+matchobj.group("exchange"));
            System.out.println("Phone = "+matchobj.group("phone"));
        } else {
            System.out.println("\nNot Matched");
        }
    }
}