public class Recursion {

    //Factorial
    public static int factorial(int num){

        if(num==1)//base case
            return 1;

        return num*factorial(num-1); //recursive case
    }

    //Fibonacci
    public static int fib(int n){
        if (n<= 1) // base case
            return n;

        return fib(n-1) + fib(n-2); //recursive case
    }

    //Sum of Array
    public static int sumArray(int[] arr, int index) {
        if (index == arr.length)
            return 0;

        return arr[index] + sumArray(arr, index + 1);
    }
        //Check if Sorted
        public static boolean isSorted(int[] arr, int index) {
            // Base case
            if (index == arr.length - 1 || arr.length == 0)
                return true;


            if (arr[index] > arr[index + 1])
                return false;

            // Recurse for the rest of the array
            return isSorted(arr, index + 1);
        }

        //finding max
    public static int FindMax(int[] arr,int index,int max){

        if (index == arr.length)
            return max;

        if (arr[index] > max)
            max = arr[index];

        return FindMax(arr,index + 1,max);
    }
    //finding min
    public static int FindMin(int[] arr,int index,int min){

        if (index == arr.length)
            return min;

        if (arr[index] < min)
            min = arr[index];

        return FindMin(arr,index + 1,min);
    }


}
