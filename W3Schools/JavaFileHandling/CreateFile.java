package W3Schools.JavaFileHandling;

import java.io.FileWriter;
import java.io.IOException;


/*

Write To a File
If you are just starting with Java, the easiest way to write text to a file is by using the FileWriter class.

In the example below, we use FileWriter together with its write() method to create and write some text into a file.

Note: When you are done, you should close the writer with the close() method:*/

public class CreateFile {
  public static void main(String[] args) {
    try{
    FileWriter myWriter = new FileWriter("Sunil2.txt");
    myWriter.write("I just Created a file using Create a IO file Concept And I named it as Sunil2.txt");
    myWriter.close();
    System.out.println("Successfully wrote to the file.");
  }catch(IOException e){
    System.out.println("An error occured");
    e.printStackTrace();
  }
}
}
