import java.util.Queue;
import java.util.LinkedList;

public class Que1{
    public static void main(String[] args){
        Queue<String> students = new LinkedList<>();
        students.offer("Hari");
        students.offer("Giri");
        students.offer("varma");
        System.out.println(students);
        // System.out.println(students.peek());
        System.out.println(students.poll());
        System.out.println(students);
    }
}

/*
Java collection framework has Queue interface 
It is FIFO ( First in First out) data structure meaning elements first inserted will be removed first 
It is used to hold elements before processing such as 
    task scheduling, buffering and message passing

Queue is interface
It implements LinkedList, PriorityQueue, ArrayQueue

Queue implementations
========================
LinkedList
    implements Queue and Deque Allows null elements
PriorityQueue

ArrayQueue

ConcurrentLinkedQueue
BlockingQueue
*/