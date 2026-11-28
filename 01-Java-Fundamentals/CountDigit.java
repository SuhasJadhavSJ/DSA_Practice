public class CountDigit {
    public static void main(String[] args) {
        int digit = 456789;
        int count = 0;
        while (digit>0) {
            count++;
            digit = digit/10;
        }
        System.out.println("Digit Count :"+ count);
    }
}
