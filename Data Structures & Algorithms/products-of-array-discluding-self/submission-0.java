class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int zeroIndex = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                if (zeroIndex >= 0) {
                    int[] soln = new int[nums.length];
                    return soln;
                }
                zeroIndex = i;
                continue;
            }
            prod *= nums[i];
        }

        int[] sol = new int[nums.length];
        int actualProd = zeroIndex < 0 ? prod : 0;

        for (int i = 0; i < sol.length; i++) {
            if (i == zeroIndex) {
                sol[i] = prod;
                continue;
            }
            sol[i] = actualProd / nums[i];
        }

        return sol;
    }
}  
