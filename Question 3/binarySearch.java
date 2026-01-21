public class binarySearch {
    // Binary search requires a sorted array because it decides whether to search
    // the left or right half by comparing the middle element with the target.
    // Without sorting, this comparison gives no information about where the
    // target might be, so half the array cannot be safely discarded.

    // Time Complexity:  O(log n)
    // Space Complexity:
    // O(log n) due to recursive call stack

    public static int BinarySearchIterative(int value,int[] arr){
        int low = 0;
        int high = arr.length-1;

        while(low <= high){
            int mid = (low + high) / 2;

            if (value == arr[mid]){
                return mid;
            }
            if(value > arr[mid])
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }
    public static int BinarySearchRecursive(int value,int[] arr, int low, int high){

        if (low > high)
            return -1;

        int mid = (low + high ) / 2;
        if(value == arr[mid])
            return mid;

        if(value>arr[mid])
            return BinarySearchRecursive(value,arr,mid+1,high);
        else
            return BinarySearchRecursive(value,arr,low,mid - 1);
    }
}
