package Recursion;

public class Call {
    public static void show(int start, int end){
        if(start == end){
            System.out.println(end);
            return;
        }
        System.out.println(start);
        show(start+1, end);
    }
    public static void main(String[] args) {
        show(0, 5);
    }
}
