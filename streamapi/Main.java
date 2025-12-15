import java.util.*;
import java.util.stream.*;

public class Main{
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        //pipeline of stream
        List<Integer> squares = nums.stream().map(n->n*n)  // 1, 4, 9, 16, 25...100
        .filter(n -> n>=50)  //  64, 81, 100
        .sorted()
        .collect(Collectors.toList());

        System.out.println(squares);

    }
}