//NegativeArraySizeException
import java.util.Scanner;

class Main5{
    public static void main(String[] args){
        int[] ar1 = new int[-5];
        ar1[0]=100;
        ar1[1]=200;
        ar1[3]=400;
        System.out.println(ar1[0]);
        System.out.println(ar1[2]);
        System.out.println(ar1[3]);
    }
}