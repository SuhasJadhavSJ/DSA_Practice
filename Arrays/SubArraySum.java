import java.util.HashMap;

public class SubArraySum {
    public static int subArraySum(int nums[], int k){

        int count = 0;
        int prefixSum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];

            int required = prefixSum - k;

            count += map.getOrDefault(required, 0);

            map.put(prefixSum, map.getOrDefault(prefixSum, 0)+1);

        }
        
        return count;
    }
    public static void main(String[] args) {
        int nums[] = {1,1,1};

        System.out.println(subArraySum(nums,2));
    }
}
