import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class hashmap1 {
  public static void main(String[] args) {
    HashMap<Integer, String> map = new HashMap<>();
    map.put(1, "Apple");
    map.put(2, "Banana");
    map.put(null, "Cherry"); // Allows null key
    map.put(5, null); // Allows null value
    System.out.println(map.get(1));
    map.put(9,"Sunil");
    System.out.println(map);
    map.remove(2);
    System.out.println(map.containsKey(5));
    System.out.println(map.containsValue("Anil"));
    System.out.println(map);
    // map.clear();
    // System.out.println(map);
    System.out.println("Total Maps Available =>" +" "+ map.size());

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter ID To Get Value => ");
    int getid = sc.nextInt();

    if(map.containsKey(getid));{
      System.out.println("Entered ID Excists");
      System.out.println("Value is => "+map.get(getid));
    } 
    // else {
    //   System.out.println("Enterd ID Does Not Excists");
    // }
    for(HashMap.Entry<Integer,String> entry : map.entrySet()) {
            System.out.println("Student ID = "+entry.getKey() + " Student Name : "+entry.getValue());
        }
  }
}
