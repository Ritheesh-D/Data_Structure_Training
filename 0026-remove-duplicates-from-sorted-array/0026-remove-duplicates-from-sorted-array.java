import java.util.Arrays;

class Solution {
    public int removeDuplicates(int[] nums) {

        Arrays.sort(nums);

        int count = 1;
        int left = 0;
        int right = left + 1;

        for (int i = 1; i < nums.length; i++) {

            if (nums[left] != nums[right]) {
                count++;
                left++;
                nums[left] = nums[right];
            }

            right++;
        }

        return count;
    }
}