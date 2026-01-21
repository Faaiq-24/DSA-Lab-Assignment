public class QuickSort {
    public static void QuickSort(int[] arr,int low,int high){
        if(low < high){

            int pivot = partition(arr,low,high);

            QuickSort(arr,low,pivot - 1);
            QuickSort(arr,pivot + 1,high);
        }

    }
    public static int partition(int[] arr,int low,int high){
        int pivot = arr[high];
        int idx = low -1;

        for (int j = low;j < high ; j++){
            if (arr[j] < pivot){
                idx++;
                //swap
                int temp = arr[idx];
                arr[idx] = arr[j];
                arr[j] = temp;
            }
        }
        idx++;
        int temp = arr[idx];
        arr[idx] = pivot;
        arr[high] = temp;
        return idx;
    }
}
