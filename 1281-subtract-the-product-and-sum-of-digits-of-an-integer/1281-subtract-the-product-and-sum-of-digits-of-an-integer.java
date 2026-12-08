class Solution {
    public int subtractProductAndSum(int n) {
        int res=0;
        int sum=0;
        int product=1;
        int result;
        while(n!=0){
            res=n%10;
            sum=sum+res;
            product=product*res;
            n=n/10;
        }
        return product-sum;
    }
}