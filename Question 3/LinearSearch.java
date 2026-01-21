public class LinearSearch {
    // Time Complexity: O(n)
    // Space Complexity: O(n) due to recursive call stack

    public static int LinearSearchRecursive(int[] arr,int target,int index){

        if(index == arr.length)
            return -1;

        if(arr[index] == target)
            return index;

        return LinearSearchRecursive(arr, target, index+1);

    }
    public static int FindMax(int[] arr,int index,int max){

        if (index == arr.length)
            return max;

        if (arr[index] > max)
            max = arr[index];

        return FindMax(arr,index + 1,max);
    }
    public static int FindMin(int[] arr,int index,int min){

        if (index == arr.length)
            return min;

        if (arr[index] < min)
            min = arr[index];

        return FindMin(arr,index + 1,min);
    }


}
