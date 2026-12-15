class Solution {
public:
    int minEatingSpeed(vector<int>& piles, int h) {        
        int size = piles.size();
        sort(piles.begin(), piles.end());

        int res = piles[size - 1];
        if (h == size) {
            return res;
        }

        if (size == 1) {
            return (res + h - 1) / h;
        }

        int low = 1;
        int high = piles[size - 1];

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hrs = 0;
            for (int i = 0; i < size; i++) {
                hrs += (piles[i] + mid - 1) / mid;
            }

            if (hrs <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
};
