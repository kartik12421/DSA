class Solution {
    public int singleNumber(int[] nums) {
        int zor = nums[0];
        for (int i = 1; i < nums.length; i++) {
            zor = zor ^ nums[i];
        }
        return zor;
    }
}