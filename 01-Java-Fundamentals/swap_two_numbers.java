public class swap_two_numbers {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int container;

        System.out.println("A : "+a);
        System.out.println("B :"+ b);

        container = a;
        a = b;
        b = container;
                System.out.println("A : "+a);
        System.out.println("B :"+ b);
    }
}
