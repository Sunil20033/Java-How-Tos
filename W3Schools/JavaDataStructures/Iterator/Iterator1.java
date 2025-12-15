package W3Schools.JavaDataStructures.Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Iterator1 {
  public static void main(String[] args) {
  
    // Make a collection with var
    var cars = new ArrayList<String>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("Mazda");
  
    // Get the iterator using var
    var it = cars.iterator();
  
    // Print the first item
    System.out.println(it.next());
    while(it.hasNext()){
      System.out.println(it.next());
    }
  }
}
