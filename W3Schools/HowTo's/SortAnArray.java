import java.util.Arrays;

public class SortAnArray {
  public static void main(String[] args) {
    String[] arr = {"Volvo", "BMW", "Tesla", "Ford", "Fiat", "Mazda", "Audi"};
    Arrays.sort(arr);
    for(String i : arr){
      System.out.println(i);
    }
  }
}


/*
How To Sort an Array
You can use the sort() method, found in java.util.Arrays, to sort an array:

Example
import java.util.Arrays;

public class Main {
  public static void main(String[] args) {
    String[] cars = {"Volvo", "BMW", "Tesla", "Ford", "Fiat", "Mazda", "Audi"};
    Arrays.sort(cars);
    for (String i : cars) {
      System.out.println(i);
    }
  }
}
*/