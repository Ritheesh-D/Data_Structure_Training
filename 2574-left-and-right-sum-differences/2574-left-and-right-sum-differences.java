class Solution {
    public int[] leftRightDifference(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int[] res = new int[nums.length];
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                int sum = nums[right] - nums[i];
                res[i] = Math.abs(0 - sum);
            } else if (i == nums.length - 1) {
                res[i] = nums[left - 1];
            } else {
                int rightSum = nums[right] - nums[i];
                int leftSum = nums[left - 1];
                res[i] = Math.abs(leftSum - rightSum);
            }
            left++;
        }
        return res;
    }
}