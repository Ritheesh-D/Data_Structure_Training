class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] str=s.toCharArray();
        int left=0;
        int len=0;
        for(int right=0;right<str.length;right++){
            int i=left;
            while(i<right){
                if(str[i]==str[right]){
                    left=i+1;
                    break;
                }
                i++;
            }
            int max1=right-left+1;
            len=Math.max(len,max1);
        }
        return len;
    }
}