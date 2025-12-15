//ArithmeticException
import java.util.Scanner;

class Main2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Diviser Value = ");
        int n = 10;
        int d = sc.nextInt();
        try{
            int b = n/d;
            System.out.println("\n B Value is "+b);
        }catch(ArithmeticException er1){
            System.out.println("\n Division by Zero is not Possible");
        }finally{
            System.out.println("Thanks");
        }
        System.out.println("Welcome to Jaa");
    }
}