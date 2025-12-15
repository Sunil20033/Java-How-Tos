package W3Schools.OOPs;

// Normal class
// class Animal {
//   public void makeSound() {
//     System.out.println("Animal sound");
//   }
// }

// public class Anonymous {
//   public static void main(String[] args) {
//     // Anonymous class that overrides makeSound()
//     Animal myAnimal = new Animal() {
//       public void makeSound() {
//         System.out.println("Woof woof");
//       }
//     }; // semicolon is required to end the line of code that creates the object

//     myAnimal.makeSound();
//   }
// }

// Interface
interface Greeting {
  void sayHello();
}

public class Anonymous {
  public static void main(String[] args) {
    // Anonymous class that implements Greeting
    Greeting greet = new Greeting() {
      public void sayHello() {
        System.out.println("Hello, World!");
      }
    };

    greet.sayHello();
  }
}