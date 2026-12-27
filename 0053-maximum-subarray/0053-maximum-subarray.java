//Kadan's algorithm

class Solution {
    public int maxSubArray(int[] nums) {
        int max_to_far = nums[0];
        int curr_max = 0;

        for (int i = 0; i < nums.length; i++) {
            curr_max += nums[i];
            max_to_far = Math.max(curr_max, max_to_far);

            if (curr_max < 0) {
                curr_max = 0;
            }
        }

        return max_to_far;
    }
}