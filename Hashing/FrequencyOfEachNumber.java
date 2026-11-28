package Hashing;

import java.util.HashMap;

public class FrequencyOfEachNumber {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = {4, 2, 4, 3, 2, 4};

        for(int i=0; i<arr.length-1;i++){
            int count = 1;
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], count);
            }else{
                map.put(arr[i], map.get(arr[i])+ count);
            }
        }
        System.out.println(map);
    }
}
