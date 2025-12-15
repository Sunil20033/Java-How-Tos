//throw new exception
class Main10{
    public static void main(String[] args){
        int age=10;
        if(age<18){
            throw new ArithmeticException("Not Eligible to cast vote");
        }else{
            System.out.println("You can cast your vote");
        }
    }
}