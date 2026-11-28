package Hashing;

import java.util.HashMap;

public class EqualArrays {
    public static void main(String[] args) {
        HashMap<Integer, Integer> mapA = new HashMap<>();
        HashMap<Integer, Integer> mapB = new HashMap<>();
        int[] a = {1, 2, 2, 3};
        int[] b = {2, 3, 2, 1};

        for(int i=0; i<a.length; i++){
            mapA.put(a[i], mapA.getOrDefault(a[i], 0)+1);
        }
        for(int i=0; i<b.length; i++){
            mapB.put(b[i], mapB.getOrDefault(b[i], 0)+1);
        }

        System.out.println(mapA.equals(mapB));
        
    }
}
