public class SecondLargestElementinanArray {
  
}


/*
How To Find the Second Largest Element in an Array
Find the second highest number without sorting the whole array:

ExampleGet your own Java Server
int[] nums = {12, 5, 9, 21, 21, 7};
Integer first = null, second = null;

for (int n : nums) {
  if (first == null || n > first) {
    second = first;
    first = n;
  } else if ((second == null || n > second) && n != first) {
    second = n;
  }
}

if (second != null) {
  System.out.println("Second largest: " + second);
} else {
  System.out.println("No distinct second largest value.");
}

*/