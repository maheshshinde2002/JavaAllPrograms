package Array;

public class commonNoArray {

        public static void main(String[] args) {
            int[] arr1 = {1, 3, 5, 7, 9};
            int[] arr2 = {2, 3, 6, 7, 10,3};

            System.out.println("Common elements between the two arrays:");

            for (int i = 0; i < arr1.length; i++) {
                for (int j = 0; j < arr2.length; j++) {
                    if (arr1[i] == arr2[j]) {
                        System.out.println(arr1[i]);
                        break; // avoid printing duplicates if any
                    }
                }
            }
        }
    }

