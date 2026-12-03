class Solution {
    public int maxVowels(String s, int k) {
        char[] st=s.toCharArray();
        int sum=0;
        for(int i=0;i<k;i++){
            if("aeiou".indexOf(st[i]) != -1){
                sum++;
            }
        }
        int maxs=sum;
        for(int i=k;i<st.length;i++){
            if("aeiou".indexOf(st[i]) != -1){
                sum++;
            }
            if("aeiou".indexOf(st[i-k]) != -1){
                sum--;
            }
            maxs=Math.max(maxs,sum);
        }
        return maxs;
    }
}