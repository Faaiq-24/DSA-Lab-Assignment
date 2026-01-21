public class Main {
    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        //Iterative Binary Search
        int index = binarySearch.BinarySearchIterative(20,arr);

        if (index == -1)
            System.out.println("Value not found");
        else
            System.out.println("value found at " + index ) ;

        //Recursive Binary Search
        index = binarySearch.BinarySearchRecursive(25,arr,0,arr.length-1);

        if (index == -1)
            System.out.println("Value not found");
        else
            System.out.println("value found at " + index ) ;

        //Recursive Linear Search
        index = LinearSearch.LinearSearchRecursive(arr,12,0);

        if (index == -1)
            System.out.println("Value not found");
        else
            System.out.println("value found at " + index ) ;

        //Maximum Element using Recursion
        int max = LinearSearch.FindMax(arr,
                0,
                arr[0]);
        System.out.println("Largest Element: " + max);
        //Minimum Element using Recursion
        int min = LinearSearch.FindMin(arr,0,arr[0]);
        System.out.println("Smallest Element: " + min);
    }

}
