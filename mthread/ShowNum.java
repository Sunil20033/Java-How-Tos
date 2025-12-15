class FirstThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Number = "+i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class SecondThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Good Morning");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

// class SecondThread extends Thread{
//     public void run(){
//         for(char ch='A';ch<='E';ch++){
//             System.out.println("Character ="+ch);
//             try{
//                 Thread.sleep(1000);
//             }catch(InterruptedException e){
//                 System.out.println(e);
//             }
//         }
//     }
// }

public class ShowNum{
    public static void main(String[] args){
        FirstThread t1 = new FirstThread();
        SecondThread t2 = new SecondThread();

        t1.start();
        t2.start();

    }
}