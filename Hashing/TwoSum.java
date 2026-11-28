package Hashing;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        HashMap <Integer, Integer> map = new HashMap<>();
        int[] arr = {3, 2, 4};
        int target = 6;

        for(int i=0; i<arr.length; i++){
            int needed = target - arr[i];
            if (map.containsKey(needed)) {
                System.out.println(map.get(needed )+ " " + i);
                break;
            }
            map.put(arr[i], i);
        }
    }
}
