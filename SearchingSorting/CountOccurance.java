package SearchingSorting;

public class CountOccurance {
    public static int firstOccurance(int arr[], int target){
        int left = 0;
        int right = arr.length - 1;
        int answer = -1;
        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] == target){
                answer = mid;
                right = mid - 1;
            }else if(arr[mid] < target){
                 left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return answer;
    }

    public static int lastOccurance(int arr[], int target){
        int left = 0;
        int right = arr.length - 1;

        int answer = -1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] == target){
                answer = mid;
                left = mid + 1;
            }else if(target < arr[mid]){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return answer;
    }
    public static int countOccurance(int arr[], int target){
        int first = firstOccurance(arr, target);

        if(first == -1){
            return 0;
        }
        int last = lastOccurance(arr, target);

        return last - first + 1;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 2, 4, 6, 8};
        System.out.println(countOccurance(nums, 2));
        System.out.println(countOccurance(nums, 5));
        System.out.println(countOccurance(nums, 1));
    }
}
