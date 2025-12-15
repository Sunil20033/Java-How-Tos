package W3Schools.JavaDataStructures.Algorithms;


import java.util.*;

public class Otheralgo {
  public static void main(String[] args) {
    ArrayList<Integer> numbers = new ArrayList<>();
    numbers.add(5);
    numbers.add(1);
    numbers.add(7);
    numbers.add(3);
    numbers.add(9);

    System.out.println("Max: " + Collections.max(numbers));
    System.out.println("Min: " + Collections.min(numbers));
  }
}



// public class Main {
//   public static void main(String[] args) {
//     ArrayList<String> cards = new ArrayList<>();
//     cards.add("Ace");
//     cards.add("King");
//     cards.add("Queen");
//     cards.add("Jack");

//     Collections.shuffle(cards);
//     System.out.println(cards);
//   }
// }


// public class Main {
//   public static void main(String[] args) {
//     ArrayList<String> fruits = new ArrayList<>();
//     fruits.add("Apple");
//     fruits.add("Banana");
//     fruits.add("Orange");
//     fruits.add("Banana");
//     fruits.add("Mango");

//     int count = Collections.frequency(fruits, "Banana");
//     System.out.println("Banana appears: " + count + " times");
//   }
// }

// public class Main {
//   public static void main(String[] args) {
//     ArrayList<String> fruits = new ArrayList<>();
//     fruits.add("Apple");
//     fruits.add("Banana");
//     fruits.add("Orange");
//     fruits.add("Mango");

//     Collections.swap(fruits, 0, 2); // Swap first and third element
//     System.out.println(fruits);
//   }
// }