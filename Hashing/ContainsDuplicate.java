package Hashing;

import java.util.HashSet;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 7, 9};
        HashSet<Integer> set = new HashSet<>();
        
        for(int i=0; i<arr.length; i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
            }else{
                System.out.println("Number "+ arr[i] + " is a duplicate value at index :"+ i);
                break;
            }
        }
    }
}
