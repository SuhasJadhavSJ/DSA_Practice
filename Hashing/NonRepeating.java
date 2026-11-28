package Hashing;

import java.util.HashMap;

public class NonRepeating {
    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++){
                map.put(arr[i], map.getOrDefault(arr[i],0)+1);
            
        }
        for(int i=0; i<arr.length; i++){
            if(map.get(arr[i])==1){
                System.out.println("First non repeated :"+ arr[i]);
                break;
            }
        }
    }
}
