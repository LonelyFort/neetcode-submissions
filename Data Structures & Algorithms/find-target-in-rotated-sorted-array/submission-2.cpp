class Solution {
public:
    int search(vector<int>& nums, int target) {
        int size = nums.size();
        if (size == 1) {
            return nums[0] == target ? 0 : -1;
        }

        int high = size - 1;
        int low = 0;

        while (high >= low) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[low] <= nums[mid]) {
                // left half sorted
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                // right half sorted
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
};
