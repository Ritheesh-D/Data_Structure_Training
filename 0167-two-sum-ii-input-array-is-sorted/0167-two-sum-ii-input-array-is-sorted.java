class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left=0;
        int sum;
        int right=numbers.length-1;
        while(left < right){
            sum = numbers[left]+numbers[right];
            if(sum==target){
                return new int[]{left+1,right+1};
            }
            if(sum > target){
                right--;
            }else{
                left++;
            }
        }
        return new int[]{-1,-1};
    }
}