package BackTracking;

import java.util.*;

public class Subsets {
    public List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        helper(nums, 0, current, result);
        return result;
    }
    public static void helper(int [] nums, int index, List<Integer>current, List<List<Integer>> result){
        if(index == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[index]);
        helper(nums, index+1, current, result);
        current.remove(current.size() - 1);
        helper(nums, index+1, current, result);
    }

}
