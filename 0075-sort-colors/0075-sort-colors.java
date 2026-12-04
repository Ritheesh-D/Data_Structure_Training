class Solution {
    public void sortColors(int[] nums) {
        for (int i = 0; i < nums.length; i++) {

            int left = 0;

            while (left < nums.length-1) {

                if (nums[left] > nums[left + 1]) {

                    int temp = nums[left];
                    nums[left] = nums[left + 1];
                    nums[left + 1] = temp;
                }

                left++;
            }
        }
    }
}