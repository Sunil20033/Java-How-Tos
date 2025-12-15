import java.util.Scanner;

public class AreaOfRectangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Length of The Rectangle : ");
    Double length = sc.nextDouble();
    System.out.println("Enter the Width of The Rectangle : ");
    Double width = sc.nextDouble();
    Double area = length * width;
    System.out.println("Area Of Rectangle is : " + area);
  }
}


/*
Area of Rectangle
The area of a rectangle can be found by multiplying the length of the rectangle by the width:

Example
int length = 5; 
int width = 2; 
int area = length * width; 
System.out.println("Area of rectangle: " + area); 
Explanation: We store the rectangle's length and width in two variables.
Then we multiply them (length * width) to get the area.
Finally, we print the result, which in this example is 10.
*/