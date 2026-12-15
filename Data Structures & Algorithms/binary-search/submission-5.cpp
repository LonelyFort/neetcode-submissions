class Solution {
public:
    int search(vector<int>& nums, int target) {
        int size = nums.size();
        int hi = size - 1;
        int lo = 0;

        while (hi >= lo) {
            // printf("hi: %d\n", hi);
            // printf("lo: %d\n", lo);
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return -1;
    }
};
