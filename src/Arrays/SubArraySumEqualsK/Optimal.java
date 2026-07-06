package Arrays.SubArraySumEqualsK;
import java.util.*;
public class Optimal {
        public int subarraySum(int[] nums, int k) {
            HashMap<Integer, Integer> map = new HashMap<>();
            int sum = 0;
            int count = 0;
            map.put(0, 1);
            for (int i = 0; i < nums.length; i++) {
                sum = sum + nums[i];
                int needed = sum - k;
                if (map.containsKey(needed)) {
                    count += map.get(needed);
                }
                map.put(sum, map.getOrDefault(sum, 0) + 1);

            }
            return count;

        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter array size");
            int n = sc.nextInt();
            int[] nums = new int[n];
            System.out.println("enter the array elements");
            for (int i = 0; i < nums.length; i++) {
                nums[i] = sc.nextInt();
            }
            System.out.println("Enter K value");
            int k = sc.nextInt();

            Optimal mp = new Optimal();
            int count = mp.subarraySum(nums, k);
            System.out.println(count);
        }
    }
//TimeComplexity=O(n)
//  Space Complexity=O(n)
