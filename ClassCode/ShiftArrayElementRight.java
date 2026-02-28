package ClassCode;

public class ShiftArrayElementRight {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        int n = arr.length;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[(i + k) % n] = arr[i];
        }
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

    }
}
