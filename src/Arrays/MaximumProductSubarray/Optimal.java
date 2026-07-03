package Arrays.MaximumProductSubarray;

import java.util.Scanner;

public class Optimal {
    public int maxProduct(int[] nums)
    {
        int maxProduct=nums[0];
        int minProduct=nums[0];
        int answer=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                int temp=maxProduct;
                maxProduct=minProduct;
                minProduct=temp;

            }
            maxProduct=Math.max(nums[i],nums[i]*maxProduct);
            minProduct=Math.min(nums[i],nums[i]*minProduct);
            answer=Math.max(maxProduct,answer);
        }
        return answer;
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

        Optimal mp=new Optimal();
        int answer=mp.maxProduct(nums);
        System.out.println(answer);

    }
}
//TimeComplexity=O(n)
//Auxillary Space Complexity=O(1)