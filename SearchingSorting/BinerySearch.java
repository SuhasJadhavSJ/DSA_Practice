
package SearchingSorting;

public class BinerySearch {

    public static int binerySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target > arr[mid]) {
                left = mid + 1;
            } else if (target < arr[mid]) {
                right = mid - 1;
            } else {
                return mid;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 7, 11, 15, 19, 23, 27};
        int target = 20;

        System.out.println(binerySearch(arr, target));
    }
}
