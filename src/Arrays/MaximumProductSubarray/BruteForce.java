package Arrays.MaximumProductSubarray;

import Arrays.MoveZeros.MoveZeros;

import java.util.Scanner;

public class BruteForce {
    public int maxProduct(int[] nums) {
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            int product=1;
            for(int j=i;j<nums.length;j++)
            {
                product=product*nums[j];
                ans=Math.max(ans,product);
            }
        }
        return ans;

    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int n=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }

        BruteForce mp=new BruteForce();
        int ans=mp.maxProduct(nums);
        System.out.println(ans);

    }

}
//TimeComplexity=O(n^2)
// Auxillary Space Complexity=O(1)