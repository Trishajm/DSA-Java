package Arrays.MaximumSubarray;

import java.util.Scanner;

public class Kadane {
    public int maxSubArray(int[] nums) {
        int maxSum=Integer.MIN_VALUE;
        int currentSum=0;
        for(int i=0;i<nums.length;i++)
        {
            currentSum+=nums[i];
            maxSum=Math.max(currentSum,maxSum);
            if(currentSum<0)
                currentSum=0;
        }
        return maxSum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("enter array elements");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        Kadane mp = new Kadane();
        int maxSum = mp.maxSubArray(nums);
        System.out.println(maxSum);
    }
}
//TimeComplexity=O(n)
// Auxillary Space Complexity=O(1)

