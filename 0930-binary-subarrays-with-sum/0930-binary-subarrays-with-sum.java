class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count = 0;
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }

        int[] freq = new int[nums.length + 1];
        freq[0] = 1;

        for (int j = 0; j < nums.length; j++) {
            int needed = nums[j] - goal;
            if (needed >= 0) {
                count += freq[needed];
            }
            freq[nums[j]]++;
        }
        return count;
    }
}