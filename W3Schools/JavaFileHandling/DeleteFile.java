package W3Schools.JavaFileHandling;

import java.io.File;

//To delete a file in Java, use the delete() method:
public class DeleteFile {
  public static void main(String[] args) {
    File myObj = new File("Sunil.txt");
    if(myObj.delete()){
      System.out.println(myObj.getName() + " File deleted Succesfully");
    }else{
       System.out.println("failed to delete the file");
    }
  }
}

//You can also delete a folder. However, it must be empty:
