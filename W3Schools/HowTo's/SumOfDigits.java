import java.util.Scanner;

public class SumOfDigits {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Digits : ");
    int num = sc.nextInt();
    int sum = 0;
    int originaNum = num;

    while(num > 0){
      sum += num % 10;
      num /= 10;
    }
    System.out.println("The Sum of Didit " + originaNum + " is : " + sum);
    
  }
}


/*
Sum of Digits of a Number
Add up all digits (e.g., 352: 3 + 5 + 2 = 10):

Example
int n = 352;
int sum = 0;

while (n > 0) {
  sum += n % 10;
  n /= 10;
}

System.out.println("Sum of digits: " + sum);

Explanation: We use n % 10 to extract the last digit, add it to the sum, 
and then remove the digit with n /= 10.
*/