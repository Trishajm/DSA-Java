package Arrays.MaximunSumCircularArray;

import java.util.Scanner;

public class Circular {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum=nums[0];
        int maxSum=nums[0];
        int minSum=nums[0];
        int currentMax=nums[0];
        int currentMin=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            totalSum=totalSum+nums[i];
            currentMax=Math.max(currentMax+nums[i],nums[i]);
            maxSum=Math.max(maxSum,currentMax);
            currentMin=Math.min(nums[i],nums[i]+currentMin);
            minSum=Math.min(minSum,currentMin);

        }
        if(maxSum<0)
        {
            return maxSum;
        }
        return Math.max(maxSum,totalSum-minSum);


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

        Circular mp = new Circular();
        int ans = mp.maxSubarraySumCircular(nums);
        System.out.println(ans);
    }
}
//TimeComplexity=O(n)
// Space Complexity=O(1)

