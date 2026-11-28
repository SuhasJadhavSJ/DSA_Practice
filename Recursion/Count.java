package Recursion;

public class Count {
    public static void countDown(int n){
        if(n==0){
            return;
        }

        System.out.println(n);
        countDown(n - 1);
    }
}
