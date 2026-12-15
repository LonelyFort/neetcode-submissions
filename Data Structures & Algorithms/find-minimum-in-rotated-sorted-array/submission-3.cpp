class Solution {
public:
    int findMin(vector<int> &nums) {
        int size = nums.size();
        if (size == 1) {
            return nums[0];
        }

        int low = 0;
        int high = size - 1;

        if (nums[low] < nums[high]) {
            return nums[low];
        }

        while (low <= high) {
            int mid = low + (high - low) / 2;
            printf("low: %d\n", nums[low]);
            printf("high: %d\n", nums[high]);
            printf("mid: %d\n", nums[mid]);

            if (nums[mid] == nums[high] || nums[mid] == nums[low]) {
                break;
            }

            if (nums[low] > nums[mid]) {
                high = mid;
            } else if (nums[high] < nums[mid]) {
                low = mid;
            }
        }

        return nums[high];
    }
};
