package assignment_1;

import java.util.Arrays;

public class Q4 {
    public static void reverseArray(int[] arr) {
        if (arr == null) return;
        int l = 0, r = arr.length - 1;
        while (l < r) {
            int tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Original: " + Arrays.toString(arr));
        reverseArray(arr);
        System.out.println("Reversed: " + Arrays.toString(arr));
    }
}
