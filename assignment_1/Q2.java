package assignment_1;

import java.util.Arrays;
import java.util.Random;

public class Q2 {
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) return arr;
        int idx = new Random().nextInt(arr.length);
        int[] res = new int[arr.length - 1];
        for (int i = 0, k = 0; i < arr.length; i++) {
            if (i != idx) res[k++] = arr[i];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("After removing random: " + Arrays.toString(removeRandomElement(arr)));
    }
}
