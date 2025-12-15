import java.util.LinkedList;

public class LList1{
    public static void main(String[] args){
        LinkedList<String> students = new LinkedList<>();

        // add element
        // students.add("Ravi");
        // students.add("Hari");
        // students.add("Gopi");
        // students.add("Suri");
        // students.add("Hari");
        // students.addFirst("Varma");
        // students.addLast("Surendra");
        students.add("Sunil");
        students.addFirst("Anil");
        students.addLast("Jawargi");

        System.out.println(students.offer("Shashi"));
        System.out.println(students);
        students.offerFirst("Ramlu");
        System.out.println(students);


    //     System.out.println(students);
    //     // for(String std:students){
    //     //     System.out.println(std);
    //     // }
    //     students.remove();  // it will remove first element
    //     System.out.println(students);
    //     students.remove("Gopi");  // specific element will be removed
    //     System.out.println(students);
    //     System.out.println(students.get(0));
    //     System.out.println(students.get(9));
    // System.out.println(students.get(1));
    // System.out.println(students.remove(0));
    
    // System.out.println(students.set(0,"Nagesh"));
    //    System.out.println(students);


    //     System.out.println(students.peek()); // it will display first element
    //     System.out.println(students.peekLast()); // it will show last element
    //     students.add(2,"koti");
    //     System.out.println(students);
    //     students.set(3,"Gopi");
    //     System.out.println(students);
    //     System.out.println(students.contains("Hari"));
    //     System.out.println(students.indexOf("Hari"));
    //     System.out.println(students.lastIndexOf("Hari"));
    //     System.out.println(students.size());
    //     // LinkedList<String> students2 = (LinkedList<String>) students.clone();
    //     // System.out.println(students2);
    //     System.out.println(students.isEmpty());
    //     students.clear();
    //     System.out.println(students.isEmpty());
    //     System.out.println(students.toArray());
    }
}


/*
A linked list is a linear data structure where elements are called nodes

these nodes are connected using pointers. Unlike arrays, 

Here eleements in a linked list are not stored at contiguous memory locations

it has node structure

{data | Pointer to nex Node}

Different types of linked list
==============================
1. singly linked list  --> Each node points to the next node
2. Dobly linked list --> Each node points to both next and previous nodes
3. Circular linked list --> Last node points to the first node

Advantages
===========
*  Dynamic size that mean we increase the size and shrink also
*  Inserting and deleeting is easy  
*  Here we can maintain duplicate values also
*  we can maintain inserting order
*  we can put null values
*  it will act as List , stack , or queue

Disadvantages
===============
* Random access is not allowed 
* here it takes extract memory pointers

all methods
===========
add(E e)
add(int index,E e) -> insert element at given index not replace
addFirst()
addLast()

offer(E e) --> add element at the end (used in Queue interface)
offerFirst(E e)
offerLast(E e)

remove()
remove(int index)
remove(Object o)
removeFirst()
removeLast()

poll() -->  Removes and returns first element
pollFirst() -->
pollLast()


get(int index)
getFirst()
getLast()

peek()  --> return first element without removing it
peekFirst()
peekLast()

set(int index,E element) --> update element with given index number

contains(Object o)  --> checks if element exists
indexOf(Object o)    --> Return first index of element
lastIndexOf(Object o) --> return last index of element

size()
isEmpty()
clear()
clone()
toArray()
descendingIterator()
Iterator()

*/