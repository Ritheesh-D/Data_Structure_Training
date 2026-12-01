class NumArray {
    public int[] arr1;
    public NumArray(int[] nums) {
        arr1 =new int[nums.length];
        arr1[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            arr1[i]=nums[i]+arr1[i-1];
        } 
    }    
    public int sumRange(int left, int right) {
        if(left==0){
            return arr1[right];           
        }
        else{
            return arr1[right]-arr1[left-1];
        }
    }
}
