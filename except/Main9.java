//user defined exception
class MyException extends Exception{
    public MyException(String msg){
        super(msg);
    }
}

class Main9{
    public static void main(String[] args){
        try{
            throw new MyException("This is User Defined Exception Message");
        }catch(MyException e){
            System.out.println(e.getMessage());
        }
    }
}