class Solution {
    public List<String> summaryRanges(int[] nums) {
        ArrayList<String> res = new ArrayList<>();

        if (nums.length == 0) return res;

        for (int i = 0; i < nums.length; i++) {
            int start = nums[i];
            while ((i + 1) < nums.length && nums[i + 1] - nums[i] == 1) {
                i++;
            }

            if (start != nums[i]) { //0 != 2
                res.add("" + start + "->" + nums[i]);
            } else {
                res.add("" + start);
            }
        }

        return res;
    }
}