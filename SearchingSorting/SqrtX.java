package SearchingSorting;

public class SqrtX {
    public static int mySqrt(int x){
        int left = 0;
        int right = x;
        int answer = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (mid * mid <=x) {
                answer = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return answer;
    }
    public static void main(String[] args) {
        System.out.println(mySqrt(20)); // 4
        System.out.println(mySqrt(30)); // 5
        System.out.println(mySqrt(16)); // 4
        System.out.println(mySqrt(8));  // 2
    }
}
