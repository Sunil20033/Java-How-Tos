package W3Schools.OOPs;

public class Main3 {

    private String name = "Sunil";

    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name= newName;
    }

    public static void main(String[] args) {
    Main3 myObj = new Main3();
    myObj.setName("Sunil Javargi");
    System.out.println(myObj.getName());
  }
}
