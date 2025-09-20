package logical;

import java.util.HashMap;

public class MaxLengthArrayWithSum3 {
        public static void main(String[] args) {
            int[] nums = {1, -1, 5, -2, 3};
            int k = 3;

            int maxLength = findMaxLengthSubarrayWithSum(nums, k);
            System.out.println("Maximum length of subarray with sum " + k + " is: " + maxLength);
        }

        public static int findMaxLengthSubarrayWithSum(int[] nums, int k) {
            HashMap<Integer, Integer> sumIndexMap = new HashMap<>();
            int sum = 0, maxLen = 0;

            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];

                if (sum == k) {
                    maxLen = i + 1;
                }

                if (sumIndexMap.containsKey(sum - k)) {
                    maxLen = Math.max(maxLen, i - sumIndexMap.get(sum - k));
                }

                // only add sum to map if it doesn't already exist to ensure the longest subarray
                if (!sumIndexMap.containsKey(sum)) {
                    sumIndexMap.put(sum, i);
                }
            }

            return maxLen;
        }
    }
