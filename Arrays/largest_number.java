public class largest_number {

    public static void main(String[] args) {
        int array[] = {5,10,4,30};
        int largest = array[0];

        for(int i=1; i<array.length; i++){
            if (array[i]>largest) {
                largest = array[i];
            }
        }

        System.out.println(largest);
    }
}
