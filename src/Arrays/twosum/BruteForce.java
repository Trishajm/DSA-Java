package Arrays.twosum;
import java.util.*;

public class BruteForce {
    public int[] twosum(int[] nums ,int target)
    {
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]+nums[j] ==target)
                    return new int[]{i,j};
            }
        }
        return new int[]{};
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int n=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Enter target");
        int target=sc.nextInt();
        BruteForce bf=new BruteForce();
        int[] result=bf.twosum(nums,target);
        System.out.println("Indices:"+ Arrays.toString(result));
        sc.close();
    }
}

//TimeComplexity=O(n^2)
//Space Complexity=O(1)    -> as we dont need to cretae the extra space or datastructure