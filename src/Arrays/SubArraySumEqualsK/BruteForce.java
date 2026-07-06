package Arrays.SubArraySumEqualsK;

import java.util.Scanner;

public class BruteForce {
    public int subarraySum(int[] nums, int k) {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum = sum + nums[j];
                if (sum == k) {
                    count++;

                }

            }

        }
        return count;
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
        System.out.println("Enter K value");
        int k=sc.nextInt();

        BruteForce mp = new BruteForce();
        int count = mp.subarraySum(nums,k);
        System.out.println(count);
    }
}
//TimeComplexity=O(n^2)
// Auxillary Space Complexity=O(1)

