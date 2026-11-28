package SearchingSorting;

public class RotatedSortedArray {
    public static int search(int arr[], int target){
        int left = 0;
        int right = arr.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] == target){
                return  mid;
            }

            // Check if the left side is sorted

            if(arr[left] <= arr[mid]){
                // Id the target in the left half
                if (arr[left] <= target && target < arr[mid]) {
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }
            }else{
                // Is the target in right side
                if(arr[right] >= target && arr[mid] < target){
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {6, 7, 8, 1, 2, 3, 4, 5};

        System.out.println(search(nums, 3)); // 5
        System.out.println(search(nums, 7)); // 1
        System.out.println(search(nums, 9)); // -1
    }
}
