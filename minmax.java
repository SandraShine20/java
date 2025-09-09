// Maximum and minimum of an array :
// To solve the problem of finding the minimum and maximum elements in an array, you can follow these steps:

// Step 1: Write functions to find the minimum (setmini) and maximum (setmaxi) values in the array.

// Step 2: In the setmini function:

// Initialize a variable (mini) to INT_MAX.
// Iterate through the array, and if an element is smaller than the current mini, update mini to that element.
// Return the final value of mini.
// Step 3: In the setmaxi function:

// Initialize a variable (maxi) to INT_MIN.
// Iterate through the array, and if an element is larger than the current maxi, update maxi to that element.
// Return the final value of maxi.
// Step 4: In the main function:

// Declare an array and its size.
// Print the result ,Call the setminimum and setmaxi functions to find the minimum and maximum values.


// User function Template for Java
// User function Template for Java


class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

// Java users need to return result in Pair class
// For Example -> return new Pair(minimum,maximum)

class Solution {
    public Pair<Integer, Integer> getMinMax(int[] arr) 
    {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        // Code Here
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        return new Pair<>(min,max);
    }
}
