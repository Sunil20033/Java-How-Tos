public class SumOfAnArray {

  public static void main(String[] args) {
    int[] arr = {1,2,3,4,5};
    int sum = 0;
    int i;
    for(i=0; i<arr.length; i++){
      sum += arr[i];
    }
    System.out.println("Sum of Array is : " + sum);
  }
}

/*
Calculate the Sum of an Array
Get the sum of array elements:

Example
int[] myArray = {1, 5, 10, 25};
int sum = 0;
int i; 

// Loop through the array elements and store the sum in the sum variable
for (i = 0; i < myArray.length; i++) {
  sum += myArray[i];
}

System.out.println("The sum is: " + sum);
*/