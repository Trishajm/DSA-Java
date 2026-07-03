package Arrays.RemoveDuplicatesfromSortedArray;

import java.util.Scanner;

public class TwoPointer {
    public int removeDuplicates(int [] nums)
    {
        if(nums.length==0)
            return 0;
        int left=0;
        for(int right=1;right<nums.length;right++)
        {
                if(nums[left]!=nums[right])
                {
                    left++;
                    nums[left]=nums[right];

                }

        }
        return left+1;
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int n=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        TwoPointer p=new TwoPointer();
        int left= p.removeDuplicates(nums);
        System.out.println(left);

    }
}
//TimeComplexity=O(n)
//Auxillary Space Complexity=O(1)