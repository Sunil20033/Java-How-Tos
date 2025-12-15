public class SwapTwoVariables {

  public static void main(String[] args) {
    int a = 10;
    int b = 20;
    System.out.println("Before Swap");
    System.out.println("a = " + a + ", b = "+b);

    int temp = a;
    a= b;
    b = temp;
    System.out.println("After Swap");
    System.out.println("a = " + a + ", b = " +b);
  }
}


/*Swap Two Variables
Exchange the values of two variables using a temporary variable:
int a = 5;
int b = 10;

int temp = a;
a = b;
b = temp;

System.out.println("a = " + a + ", b = " + b);

Explanation: We save a in a temporary variable, move b into a, and then move the saved value into b. */