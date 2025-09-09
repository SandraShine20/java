// User function Template for Java

class Solution {
    public static int kthSmallest(int[] arr, int k) {
        // Your code here
        int temp;
        int len=arr.length;
        for(int j=0;j<k;j++)
        {
            for(int i=0;i<len-1;i++)
            {
                if(arr[i]<arr[i+1])
                {
                     temp=arr[i];
                     arr[i]=arr[i+1];
                     arr[i+1]=temp;
                     
              //  System.out.println(arr[i]);
                }
            }
        }
        // System.out.println(k);
        
        // System.out.println(len);
        
        // System.out.println(arr[5);
        return arr[len-k];
    }
}
