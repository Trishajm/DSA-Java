package Arrays.Threesum;

import java.util.*;

public class HashMapSolution {
    public List<List<Integer>> threesum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            HashMap<Integer, Integer> map =new HashMap<>();
            for(int j=i+1;j<nums.length;j++)
            {
                int target=-nums[i];
                int complement=target-nums[j];
                if(map.containsKey(complement))
                {
                    List<Integer> triplet=new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(complement);
                    Collections.sort(triplet);
                    if(!ans.contains(triplet))
                        ans.add(triplet);
                }
                map.put(nums[j],j);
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
            HashMapSolution mp=new HashMapSolution();
            List<List<Integer>> ans=mp.threesum(nums);
            System.out.println(ans);
        }
}
//TimeComplexity=O(n^2)
// Auxillary Space Complexity=O(n)
//Output Space=O(K) K is mumber of triplets returned
//there is another optimal solution using the two pointer which same time and out space
// with with auxillary space of O(1)