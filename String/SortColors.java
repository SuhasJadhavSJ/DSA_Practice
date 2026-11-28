import java.util.Arrays;

public class SortColors {
    public static void main(String[] args) {
        int colors[] = {1, 2, 1, 0, 2, 0};
        int left = 0;
        int mid = 0;
        int right = colors.length - 1;

        while (mid <= right) {
            if (colors[mid] == 0) {
                int temp = colors[left];
                colors[left] = colors[mid];
                colors[mid] = temp;
                mid++;
                left++;
            } else if (colors[mid] == 1) {
                mid++;
            } else {
                int temp = colors[right];
                colors[right] = colors[mid];
                colors[mid] = temp;
                right--;
            }
        }

        // Fix: Use Arrays.toString() to print array contents
        System.out.println(Arrays.toString(colors));
    }
}
