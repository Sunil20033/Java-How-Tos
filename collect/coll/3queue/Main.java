
class ArrayQueue{

        private int front,rear,size;
        private int capacity;
        private int[] queue;

        //Constructor
        public ArrayQueue(int capacity){
            this.capacity = capacity;
            this.queue = new int[capacity];
            this.front = 0;
            this.rear = -1;
            this.size = 0;
        }

        //Enqueue --> add element to the queue
        public void enqueue(int data){
            if(isFull()){
                System.out.println("Queue is full con not enqueue "+data);
                return;
            }
            rear = (rear + 1) % capacity;
            queue[rear] = data;
            size++;
            System.out.println(data+" Enqueued to Queue");
        }

        public int deque(){
            if(isEmpty()){
                System.out.println("Queue is Empty , can not dequue");
                return -1;
            }
            int data = queue[front];
            front = (front+1) % capacity;
            size--;
            return data;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty, No front element");
                return -1;
            }
            return queue[front];
        }

        public void display(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return;
            }
            System.out.print("Queue Elements => ");
            for(int i=0;i<size;i++){
                System.out.print(queue[(front + i) % capacity]+" ");
            }
            System.out.println();
        }

        public boolean isEmpty(){
            return size == 0;
        }

        public boolean isFull(){
            return size == capacity;
        }
    }

public class Main{
    public static void main(String[] args){
        ArrayQueue q1 = new ArrayQueue(5);

        q1.enqueue(100);
        q1.enqueue(200);
        q1.enqueue(300);
        q1.enqueue(400);
        q1.enqueue(500);

        q1.display();

        // System.out.println("Dequeued "+q1.deque());
        // q1.display();
        // System.out.println("Front element "+q1.peek());
        // q1.display();
        q1.enqueue(600);
        // q1.display();
    }
}





/*
what is ArrayQueue?
An arrayQueue is a type of Queue data structure implemented using a fixed-size 
It follows FIFO
Enqueue --> Add an element at the rear
Dequeue --> Remove an element from the front

Properties
    front       -> index of the first element
    Rear        => index of the last element
    Capacity    => Maximum number of elements the queue can hold
    Size        => Current number of elements in the queue

Basic Operations
===================
1. Enqueue(insert element)
2. Dequeu(remove element)
3. Peek/Front
4. isEmpty/isFull
*/