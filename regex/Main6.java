import java.util.regex.*;
import java.util.Scanner;

public class Main6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Email Address = ");
        String email = sc.nextLine();
        String re = "^[a-z][\\w._-]{2,24}@[a-z]{3,10}[.][a-z]{2,4}$";

        if (Pattern.matches(re,email)){
            System.out.println("\nValid Email Address");
        } else {
            System.out.println("\nInavalid Email Address");
        }
    }
}

//matches() --> checks if the entire text matches the pattern
//lookingAt() --> checks if the begining of the text matches the pattern
//start()  --> Returns the string index of the match
//end()   --> Returns the ending index of the match
//string.replaceAll()
//

//Flags
//Pattern.MULTILINE
//Pattern.DOTALL
