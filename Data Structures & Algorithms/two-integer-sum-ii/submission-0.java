class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            System.out.println("Left: " + left + " Right: " + right);
            if (numbers[left] + numbers[right] == target) break;
            if (numbers[left] + numbers[right] < target) left++;
            else right--;
        }

        System.out.println("Left: " + left + " Right: " + right);

        int [] res = {left + 1, right + 1};
        return res;
    }
}
