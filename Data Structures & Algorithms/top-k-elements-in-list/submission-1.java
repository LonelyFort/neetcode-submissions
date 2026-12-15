class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] store = new int[2000];

        for (int i = 0; i < nums.length; i++) {
            store[nums[i] + 1000]++;
        }

        int[] sol = new int[k];
        for (int j = 0; j < k; j++) {
            int maxCount = -9999;
            int maxValue = 0;
            for (int l = 0; l < 2000; l++) {
                if (maxCount < store[l]) {
                    maxValue = l - 1000;
                    maxCount = store[l];
                }
            }
            sol[j] = maxValue;
            store[maxValue + 1000] = -99999;
        }
        return sol;
    }
}
