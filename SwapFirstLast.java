import java.util.Arrays;

public class SwapFirstLast {
    public static void swapFirstAndLast(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
    }

    public static void main(String[] args) {
        int[] values = {100, 200, 300, 400, 500};
        System.out.println("Before: " + Arrays.toString(values));
        swapFirstAndLast(values);
        System.out.println("After:  " + Arrays.toString(values));
    }
}
