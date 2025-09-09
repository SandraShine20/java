
//sort an array of 0s, 1s and 2s
class zeroandone_sort {

    static void sort012(int[] arr) {
        int n = arr.length;
        int c0 = 0, c1 = 0, c2 = 0;

        // Count 
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) 
                c0++;
            else if (arr[i] == 1) 
                c1++;
            else 
                c2++;
        }

        int idx = 0;

        for (int i = 0; i < c0; i++)
            arr[idx++] = 0;

        for (int i = 0; i < c1; i++)
            arr[idx++] = 1;

        for (int i = 0; i < c2; i++)
            arr[idx++] = 2;
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 2, 0, 1, 2};

        System.out.println("Original Array:");
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();
        sort012(a);

        System.out.println("Sorted Array:");
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
