package W3Schools.JavaFileHandling;

import java.io.File;

//Get File Information
// To get more information about a file, use any of the File methods:
public class ReadFile {
  public static void main(String[] args) {
    File myObj = new File("Sunil2.txt");
    if(myObj.exists()){
      System.out.println("File NAme: " + myObj.getName());
      System.out.println("absolute path: " + myObj.getAbsolutePath());
      System.out.println("Writtabel: " + myObj.canWrite());
      System.out.println("Readable: "+ myObj.canRead());
      System.out.println("File Size In Bytes: " + myObj.length());
    }else{
      System.out.println("File Doesnot Exists");
    }
  }
}

