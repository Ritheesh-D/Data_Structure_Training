class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int y=0;
        int result=x;
        while(x!=0){
        int rev= x % 10;
        y = y*10+rev;
        x = x/10;
    }
    if(result==y){
        return true;
    }else{
        return false;
    }
    
    }
}