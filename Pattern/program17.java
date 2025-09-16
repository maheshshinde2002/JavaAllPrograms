package Pattern;

public class program17 {
    public static void main(String[] args) {
        String[] elements = {"5", "d", "3", "b", "1"};

        // Outer loop for rows
        for (int i = 0; i < elements.length; i++) {
            // Inner loop to print elements from current index to end
            for (int j = i; j < elements.length; j++) {
                System.out.print(elements[j] + " ");
            }

            System.out.println();
        }
    }
}
