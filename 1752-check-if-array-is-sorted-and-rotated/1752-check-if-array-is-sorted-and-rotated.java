class Solution {
    public boolean check(int[] nums) {
        boolean x = false;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] > nums[(i + 1) % n]) {
                if (x) return false;
                x = true;
            }
        }

        return true;
    }
}