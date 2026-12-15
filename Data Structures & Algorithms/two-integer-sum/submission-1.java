class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(target - nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                if (i == map.get(nums[i])) continue;
                if (i < map.get(nums[i])) {
                    int[] sol = new int[2];
                    sol[0] = i;
                    sol[1] = map.get(nums[i]);
                    return sol;
                }
                int[] sol = new int[2];
                sol[0] = map.get(nums[i]);
                sol[1] = map.get(i);
                return sol;
            }
        }
        return null;
    }
}
