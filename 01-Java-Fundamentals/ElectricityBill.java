import java.util.Scanner;
public class ElectricityBill {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the units : ");
        int units = s.nextInt();
        int bill = 0;
        if (units<=100) {
            bill = units * 2;
            System.out.println("Bill :"+ bill);
        }else if (units<=200) {
            bill = 100 * 2 + (units - 100) * 3;
            System.out.println("Bill : "+ bill);
        }else{
            bill = 100 * 2 + 100 * 3 + (units - 200) * 5;
            System.out.println("Bill :"+ bill);
        }
        s.close();
    }
}
