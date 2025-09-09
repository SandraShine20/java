//finds the union of two arrays and stores unique elements in an ArrayList.

import java.util.ArrayList;
import java.util.Arrays;

public class union_Arraylist {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        ArrayList<Integer> union = new ArrayList<>();
        for (int num : a) {
            if (!union.contains(num)) {
                union.add(num);
            }
        }
        for (int num : b) {
            if (!union.contains(num)) {
                union.add(num);
            }
        }
        return union;
    }
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));

        ArrayList<Integer> result = findUnion(arr1, arr2);

        System.out.println("Union of Arrays: " + result);
    }
}
