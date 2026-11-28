public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20};

        int largest = arr[0];
        int secondLargest = 0;
        boolean foundSecond = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                foundSecond = true;
            } else if (arr[i] < largest &&
                       (!foundSecond || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                foundSecond = true;
            }
        }

        System.out.println("Largest Number: " + largest);

        if (foundSecond) {
            System.out.println("Second Largest Number: " + secondLargest);
        } else {
            System.out.println("No second-largest distinct value exists.");
        }
    }
}