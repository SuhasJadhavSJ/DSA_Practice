package GreedyAlgorithm;

public class BinarySearchOnAnswer {
    public int splitArray(int nums[], int k){
        int low = 0;
        int high = 0;

        for(int i=0; i<nums.length; i++){
            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        while (low<high) {
            int mid = low + (high - low) / 2;

            if(canSplit(nums, k, mid)){
                high = mid;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }

    public boolean canSplit(int nums[], int k, int maxAllowed){
        int group = 1;
        int currentSum = 0;

        for(int i=0; i<nums.length; i++){
            if(currentSum + nums[i]>maxAllowed){
                group++;
                currentSum+= nums[i];
            }else{
                currentSum += nums[i];
            }
        }
        return group <= k;
    }
    public static void main(String[] args) {
        
    }
}
