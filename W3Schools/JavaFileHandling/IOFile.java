package W3Schools.JavaFileHandling;


import java.io.File;
import java.io.IOException;

/*Java File Handling
The File class from the java.io package, allows us to work with files.

To use the File class, create an object of the class, and specify the filename or directory name: 

-->Create a File
In Java, you can create a new file with the createNewFile() method from the File class.

This method returns:

true - if the file was created successfully
false - if the file already exists
Note that the method is enclosed in a try...catch block. This is necessary because it throws an IOException if an error occurs (if the file cannot be created for some reason): */



public class IOFile {
  public static void main(String[] args) {
    try{
      File myObj = new File("Sunil.txt");
      if(myObj.createNewFile()){
        System.out.println("File is created " +myObj.getName());
      }else{
        System.out.println("File already exists");
      }
    }catch(IOException e) {
      System.out.println("An error occured");
    }
  }
}
