class Solution {
    public int maxSubArray(int[] nums) {
        int max_to_far = nums[0];
        int curr_max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            curr_max = Math.max(nums[i], nums[i] + curr_max);

            max_to_far = Math.max(curr_max, max_to_far);
        }

        return max_to_far;
    }
}