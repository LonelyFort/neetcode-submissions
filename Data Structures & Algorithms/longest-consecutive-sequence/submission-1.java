class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Integer> key = new HashMap<>();

        for (int num : nums) {
            key.put(num, 1);
        }

        int maxCount = 0;

        for (int num : nums) {
            int count = 0;
            int curr = num;
            while (key.containsKey(curr)) {
                count++;
                curr++;
            }
            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}
