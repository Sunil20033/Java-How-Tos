import java.util.Scanner;
import java.util.regex.*;

public class Main1{
    public static void main(String[] args){
        // meta character to design pattern
        // [] ^  $  {m,n} (value1|value2|value3) . ? *
        // \d \D \s \S \w \W
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter something here = ");
        String str1 = sc.nextLine();
        String pat = "\\W"; // only single digit
        // String pat = "\\w"; // only single digit
        // String pat = "\\S"; // only single digit
        // String pat = "\\s"; // only single digit
        // String pat = "\\D"; // only single digit
        // String pat = "\\d"; // only single digit
        Pattern patObj = Pattern.compile(pat);
        Matcher matchobj = patObj.matcher(str1);
        if(matchobj.matches()){
            System.out.println("\nMatched");
        } else {
            System.out.println("\nNot Matched");
        }
    }
}