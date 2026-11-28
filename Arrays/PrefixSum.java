import java.util.*;

public class PrefixSum {
    public static int rangeSumCal(int[]arr, int left, int right){
        int sum;

        if(left == 0){
            sum = arr[right];
        }else{
            sum = arr[right] - arr[left - 1];
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] nums = {2,4,1,3,6};

        int[] prefix = new int[nums.length];
        
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            sum = sum + nums[i];
            prefix[i] = sum;
        }

        System.out.println("Enter and range from : 0 to "+(nums.length-1));
        System.out.println("Enter start range :");
        int start = s.nextInt();
        System.out.println("Enter End Range :");
        int end = s.nextInt();

        int rangeSum = rangeSumCal(prefix, start, end);

        System.out.println("Range Sum is :"+ rangeSum);

        s.close();
    }
}