package Arrays.MoveZeros;
import java.util.Scanner;
public class MoveZeros {
    public void twoPointer(int[] nums)
    {
        int j=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                nums[j]=nums[i];
                j++;
            }
        }
        while(j<nums.length)
        {
            nums[j++]=0;
        }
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

        MoveZeros mp=new MoveZeros();
        mp.twoPointer(nums);
        for(int i=0;i<nums.length;i++)
        System.out.println(nums[i]);

    }

}

//TimeComplexity=O(n)
//Space Complexity=O(1)
// another approach which uses the O(n^2) as the time complexity