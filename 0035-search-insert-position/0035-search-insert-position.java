class Solution {
    public int searchInsert(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        if (target < nums[0]) {
            return 0;
        }
        int left = 0;
        int right = left + 1;
        int sum;
        for (int i = 0; i < nums.length; i++) {
            if ((nums[left] < target) && (right == nums.length || nums[right] > target)) {
                return sum = left + 1;
            } else {
                left++;
                right++;
            }
        }
        return -1;
    }
}