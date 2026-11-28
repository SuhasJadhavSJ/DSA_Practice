public class first_occurance {
    public static void main(String[] args) {
        int arr[] = {1,5,3,5,1};
        int largest = arr[0];
        int largestIndex = 0;

        for(int i=1; i<arr.length; i++){
            if (arr[i]>largest) {
                largest = arr[i];
                largestIndex = i;
            }
        }
        System.out.println("Largest Number :"+largest);
        System.out.println("Indext : "+ largestIndex);
    }
}
