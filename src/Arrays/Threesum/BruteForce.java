package Arrays.Threesum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class BruteForce {

    public List<List<Integer>> threesum(int[] nums)
    {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                for(int k=j+1;k<nums.length;k++)
                {
                    if(nums[i]+nums[j]+nums[k]==0)
                    {
                        List<Integer> triplet=new ArrayList<>();
                        triplet.add(nums[i]);
                        triplet.add(nums[j]);
                        triplet.add(nums[k]);
                        Collections.sort(triplet);
                        if(!ans.contains(triplet))
                        ans.add(triplet);
                    }

                }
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
        System.out.println("Enter array elements");
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        BruteForce mp=new BruteForce();
        List<List<Integer>> ans=mp.threesum(nums);
        System.out.println(ans);
    }

}
//TimeComplexity=O(n^3)
// Auxillary Space Complexity=O(1)
//Output Space=O(K) K is mumber of triplets returned