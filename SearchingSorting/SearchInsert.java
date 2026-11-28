package SearchingSorting;

public class SearchInsert {

    public static int searchInsert(int arr[], int target){
        int left = 0;
        int right = arr.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return  left;
    }
    public static void main(String[] args) {
        int nums[] = {1,3,4,5,6};

        System.out.println(searchInsert(nums, 2));
        System.out.println(searchInsert(nums, 7));
    }
}
