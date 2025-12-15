import java.util.*;
import java.util.stream.*;

public class Main2{
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

        // Runs operations in 
        nums.parallelStream()
            .map(n -> n+n)
            .forEach(System.out::println);
    }
}


/*
what is parallelStream()
========================
It is method in java Stream API 
It will allow you to process elements of a collection in parallel
Using multiple threads automatically

It splits teh data into parts and runs operatins on multiple threads 
and combining the result at the end

This will help in speeding up performance when you have a large amount of data

collection.parallelStrem()

It will create a parallel stream from a collection like List, Set

stream()           --> is sequential one by one
parallelStream()   --> it will create threads to read and process data parallrl

when we go for parallelStrem()
==============================
1. the dataset is large
2. The peration is independent if data is mutable and not to share
3. CPU has multiple cores like modern processors

not to create 
=============
data set is very small
when we have I/O operations like reading file, datababase read
if we have very strict order of results


*/