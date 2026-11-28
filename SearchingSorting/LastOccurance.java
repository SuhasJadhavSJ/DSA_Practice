package SearchingSorting;

public class LastOccurance {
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
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 2, 4, 6, 8};

        System.out.println(lastOccurance(nums, 2));
        System.out.println(lastOccurance(nums, 5));
    }
}
