package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public static List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        helper(candidates,0, target, current, result);

        return result;
    }
    public static void helper(int[] candidates, int index, int target, List<Integer> current, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(current));
            return;
        }

        if(target < 0 || index == candidates.length){
            return;
        }
        current.add(candidates[index]);
        helper(candidates, index, target - candidates[index], current, result);
        current.remove(current.size() - 1);
        helper(candidates, index+1, target, current, result);
    }
}
