package Hashing;

import java.util.HashMap;

public class MostFrequency {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = {2, 3, 2, 5, 3, 2, 5};

        for(int i=0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        int freq = map.get(arr[0]);
        int num = arr[0];
        for(int i=1; i<arr.length; i++){
            int value = map.get(arr[i]);
            if (value>freq) {
                freq = value;
                num = arr[i];
            }
        }
        System.out.println("Most Freq :"+ num);
        System.out.println("Frequency :"+ freq);
    }
}
