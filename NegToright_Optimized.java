//  to segregate positive and negative numbers

import java.util.Arrays;

public class NegToright_Optimized {

    static class Solution {
        public void segregateElements(int[] arr) {
            int n = arr.length;
            int[] temp = new int[n];
            int index = 0;
            // Copy positives
            for (int i = 0; i < n; i++) {
                if (arr[i] >= 0) {
                    temp[index++] = arr[i];
                }
            }
            // Copy negatives
            for (int i = 0; i < n; i++) {
                if (arr[i] < 0) {
                    temp[index++] = arr[i];
                }
            }

            // Copy back to original array
            for (int i = 0; i < n; i++) {
                arr[i] = temp[i];
            }
        }
    }

    // Main method to test
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, -5, 6, -7, 8};

        System.out.println("Original Array: " + Arrays.toString(arr));

        Solution sol = new Solution();
        sol.segregateElements(arr);

        System.out.println("Modified Array: " + Arrays.toString(arr));
    }
}
