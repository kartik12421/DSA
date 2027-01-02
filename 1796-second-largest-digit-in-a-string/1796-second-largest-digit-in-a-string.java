class Solution {
    public int secondHighest(String s) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) map.put(ch - '0', map.getOrDefault(ch - '0', 0) + 1);
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int val : map.keySet()) {

            if (val > first) {
                second = first;
                first = val;
            }

            else if (val > second && val < first) second = val;

        }

        return second == Integer.MIN_VALUE ? -1 : second;
    }
}