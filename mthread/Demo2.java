public class Demo2 extends Thread { 
 @Override 
 public void run() { 
  for (int i = 0; i < 5; i++) { 
   System.out.println("child thread"); 
  } 
 } 
 
 public static void main(String[] args) { 
  Demo2 d=new Demo2(); 
  d.start(); 
  for (int i = 0; i < 5; i++) { 
   System.out.println("main thread"); 
  } 
 } 
}  