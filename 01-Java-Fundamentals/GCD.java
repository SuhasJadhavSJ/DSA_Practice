import java.util.Scanner;
public class GCD {
    public static int find(int a, int b){
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter number a :");
        int a = s.nextInt();
        System.out.println("Enter number b :");
        int b = s.nextInt();

        System.out.println(find(a, b));

        s.close();

    }
}
