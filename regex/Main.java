// import java.util.Scanner;
// import java.util.regex.*;
// public class Main{
//     public static void main(String[] args){
//         // meta character to design pattern
//         // [] ^  $  {m,n} (value1|value2|value3) . ? *
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter something here = ");
//         String str1 = sc.nextLine();
//         String pat = "java[123]*"; // 
//         // String pat = "java8*"; // 
//         // String pat = "java[123]?"; // 
//         // String pat = "java8?"; // 
//         // String pat = "[0-9].[0-9]"; // 
//         // String pat = "[0-9].."; // 
//         // String pat = "[0-9]."; // 
//         // String pat = "(python|java|react|next)"; // 
//         // String pat = "^[0-9]$"; // 
//         // String pat = "[0-9]{3,5}"; // 3 or 4 or 5 digit numbers only
//         // String pat = "[0-9]{3,}"; // 3digit or moret than 3 digit numbers
//         // String pat = "[6-9][0-9]{9}"; // 10digit indian mobile number
//         // String pat = "[0-9]{10}"; // 10digit
//         // String pat = "[0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9][0-9]"; // 10digit
//         // String pat = "[0-9][0-9]"; // any two digit 0-9
//         // String pat = "[9-0]"; // bad range PatternSyntaxException
//         // String pat = "[0-9]"; // any single digit 0-9
//         // String pat = "[0123456789]"; // any single digit 0-9
//         Pattern patObj = Pattern.compile(pat);
//         Matcher matchobj = patObj.matcher(str1);
//         if(matchobj.matches()){
//             System.out.println("\nMatched");
//         } else {
//             System.out.println("\nNot Matched");
//         }
//     }
// }

// import java.time.DayOfWeek;
// import java.time.LocalDate;

import java.util.Scanner;

public class Main{
    public static void main(String [] args){
       
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter Registered NAme= "); 
        // String name = sc.next();
        // switch (name) {
        //     case "Sunil":
        //         System.out.println("Hi Brother How are you");
        //         break;
        //     case "Sachin":
        //         System.out.println("Your Are Gay");
        //         break;
        //     default:
        //         System.out.println("Enter Registerd name");
        //         break;
        // }

        // int i =22;
        // while (i>=20) {
        //     System.out.println("Number is : "+ i);
        //     i++;
        //     if(i==29){
        //         System.out.println("THe System stopes here");
        //         break;
        //     }
        // }
        
        // int i = 0;
        // do {
        //     System.out.println(i);
        // } while (i < 5);

        int number = 142;
        for(int i=1;i<=10;i++){
            System.out.println(number + "X" + i + "=" + (number*i));
        }
        
}
}