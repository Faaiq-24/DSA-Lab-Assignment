public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8};

        MergeSort.divide(arr,0,arr.length-1);
        System.out.println("Sorted through Merge Sort");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
        int[] arr1= {5, 1, 4, 2, 8};
        QuickSort.QuickSort(arr1,0,arr1.length-1);
        System.out.println("Sorted through Quick Sort");
        for(int i = 0;i<arr1.length;i++){
            System.out.print(arr1[i]+ " ");
        }
    }
}
/*
MERGE SORT
Time Complexity:
- Best Case:    O(n log n)
- Average Case: O(n log n)
- Worst Case:   O(n log n)
Space Complexity:
- O(n)     // Extra space for merging
- O(log n) // Recursive call stack
*/

/*
QUICK SORT
Time Complexity:
- Best Case:    O(n log n)
- Average Case: O(n log n)
- Worst Case:   O(n^2)
Space Complexity:
- Best/Average Case: O(log n) // Recursive call stack
- Worst Case:        O(n)
*/
