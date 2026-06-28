package Arrays.twosum;
import java.util.*;
public class HashMapSolution{
    public int[] twosum(int[] nums,int target)
    {
        HashMap<Integer, Integer> map =new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int complement=target-nums[i];
            if(map.containsKey(complement))
            {
                return new int[]{map.get(complement),i};
            }
            map.put(nums[i],i);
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
        HashMapSolution hp=new HashMapSolution();
        int[] result=hp.twosum(nums,target);
        System.out.println("Indices:"+ Arrays.toString(result));
        sc.close();
    }
}

//TimeComplexity=O(n)   only one loop runs through the array,and map.get(),put(),containsKey() take O(1) on average
//Space Complexity=O(n)  -> as this store every element in the hashmap
