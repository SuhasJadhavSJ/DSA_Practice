package SearchingSorting;

import java.util.Arrays;

public class InsertionSort {
    public static int[] insertionSort(int arr[]){
        for(int i=1; i<arr.length; i++){
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j]>key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};

        System.out.println(Arrays.toString(insertionSort(arr)));
    }
}
