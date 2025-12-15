package W3Schools.OOPs;
import java.util.*;

class main1 {

  protected String name = "sunil j";
  public void names(){
    System.out.println("Here are the names you want");


  }

  public static void main(String[] args) {
    main1 obj = new main1();
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Name : ");
    String Lname = sc.nextLine();
    System.out.println("Your Name Is : " + Lname);

  }
}