package assignment_1;

public class Q8 {
    public static int findIndex(int[] arr, int target) {
        if (arr == null) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 45, 60};
        System.out.println("Index of 30: " + findIndex(arr, 30));
        System.out.println("Index of 99: " + findIndex(arr, 99));
    }
}
