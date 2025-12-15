import java.util.Scanner;

public class AddTwoNumbers {

  public static void main(String[] args) {
    // int a,b,Modulus;
    int a,b,sum;
    Scanner myObj = new Scanner(System.in);
    System.out.println("Enter first Number : ");
    a = myObj.nextInt();
    System.out.println("Enter Second Number : ");
    b = myObj.nextInt();
    sum = a+b;
    System.out.println("The Sum of Two Numbers is : " + sum);

    // Modulus = a %= b;
    // if (Modulus == 0) {
    // System.out.println("The Modulus of Two Numbers is : "+Modulus);
    // }else{
    //   System.out.println("The Module is Not Exact Zero : " + Modulus);
    // }
  }
}

/*
Add Two Numbers
Learn how to add two numbers in Java:
Explanation: We create two integer variables (x and y) and assign them values. 
The expression x + y is stored in the variable sum. Finally, we print the result with System.out.println().


Add Two Numbers with User Input
Learn how to add two numbers with user input:
Explanation: Here we use the Scanner class to read two numbers from the keyboard. 
The method nextInt() reads an integer from the user. We then add the two numbers together and print the result.


 */