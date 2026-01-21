public class Main {
    public static void main(String[] args) {

        //factorial
        System.out.println("Factorial: " + Recursion.factorial(5));

        //fibonacci
        System.out.println("Fibonacci Number: " + Recursion.fib(6));
        //sum of array
        int[] arr = {2, 4, 6, 8};
        System.out.println("Sum: " + Recursion.sumArray(arr,0));
        //checking if sorted
        int[] arr1 = {3, 5, 7, 9};

        if( Recursion.isSorted(arr1,0) )
            System.out.println("The array is sorted");
        else
            System.out.println("The array is not sorted");


    }
}