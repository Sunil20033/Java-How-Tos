class Calc<T extends Number>{
    public double add(T a,T b){
        return a.doubleValue() + b.doubleValue();
//     }
}


public class Main3{
    public static void main(String[] args){
        Calc<Integer> calc = new Calc<>();
        System.out.println(calc.add(100,200));
        // Calc<String> calc2 = new Calc<>();
        // System.out.println(calc2.add(100,200));
    }
}