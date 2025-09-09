class negativetoright {
    public void segregateElements(int[] arr) {
        int n = arr.length;
        int count = 0; // how many negatives moved to end

        for (int i = 0; i < n - count; ) {
            if (arr[i] < 0) {
                int temp = arr[i];
                    
                // Shift all elements left from index i
                for (int j = i; j < n - 1; j++) {
                    arr[j] = arr[j + 1];
                }

                // Place the negative number at the end
                arr[n - 1] = temp;

                count++; 
            } else {
                i++; // Move forward if current element is positive
            }
        }
    }
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Main method for testing
    public static void main(String[] args) {
        negativetoright sol = new negativetoright();
        int[] arr = {1, -2, 3, -4, 5};
        sol.segregateElements(arr);
        printArray(arr); // Output: 1 3 5 -2 -4
    }
}



