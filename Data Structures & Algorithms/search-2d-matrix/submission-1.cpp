class Solution {
public:
    bool searchMatrix(vector<vector<int>>& matrix, int target) {
        int m = matrix.size();
        int n = matrix[0].size();

        int r_hi = m - 1;
        int r_lo = 0;
        int row = 0;

        while (r_hi >= r_lo) {
            int mid = r_lo + (r_hi - r_lo) / 2;

            if (matrix[mid][0] == target) {
                return true;
            }

            if (matrix[mid][0] > target) {
                r_hi = mid - 1;
            } else {
                r_lo = mid + 1;
            }
        }

        row = r_hi;
        if (row < 0) {
            return false;
        }
        int c_hi = n - 1;
        int c_lo = 0;

        while (c_hi >= c_lo) {
            int mid = c_lo + (c_hi - c_lo) / 2;

            if (matrix[row][mid] == target) {
                return true;
            }

            if (matrix[row][mid] > target) {
                c_hi = mid - 1;
            } else {
                c_lo = mid + 1;
            }
        }
        
        return false;
    }
};
