import java.util.regex.*;
import java.util.Scanner;

public class Main7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Password = ");
        String pwd = sc.nextLine();
        System.out.println("Your Password is "+pwd.replaceAll("[a-zA-Z0-9._-]{11}","***********"));
    }
}

//lookingAt() --> checks if the begining of the text matches the pattern
//string.replaceAll()
//

//Flags
//Pattern.MULTILINE
//Pattern.DOTALL
