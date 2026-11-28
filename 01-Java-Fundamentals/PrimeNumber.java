import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter a number :");
        int num = s.nextInt();
        boolean isPrime = true;

        if (num<2) {
            System.out.println("Not Prime");
        }
        else{
            for(int i=2; i<num; i++){
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("Prime");
            }
            else{
                System.out.println("Not Prime");
            }
        }

    }
}
