//It uses a LinkedHashSet to remove duplicates while preserving the order.
import java.util.*;

class rmduplicate {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> ar = new ArrayList<>();
        for (int i : arr) {
            ar.add(i);
        }
        ArrayList<Integer> newar = new ArrayList<>(new LinkedHashSet<>(ar));
        return newar;
    }

    // Main method to test
    public static void main(String[] args) {
        rmduplicate obj = new rmduplicate();

        int[] arr = {1, 2, 3, 2, 4, 1, 5, 3, 6};
        System.out.println("Original Array: " + Arrays.toString(arr));

        ArrayList<Integer> result = obj.removeDuplicates(arr);
        System.out.println("Array after removing duplicates: " + result);
    }
}
