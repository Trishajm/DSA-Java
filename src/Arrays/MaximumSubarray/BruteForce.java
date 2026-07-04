package Arrays.MaximumSubarray;

import java.util.Scanner;

public class BruteForce {
    public int maxSubArray(int[] nums) {
        int answer = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum = sum + nums[j];
                answer = Math.max(sum, answer);
            }
        }
        return answer;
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

        BruteForce mp = new BruteForce();
        int ans = mp.maxSubArray(nums);
        System.out.println(ans);
    }
}
//TimeComplexity=O(n^2)
// Auxillary Space Complexity=O(1)