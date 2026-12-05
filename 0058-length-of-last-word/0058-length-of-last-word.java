class Solution {
    public int lengthOfLastWord(String s) {
        String[] sc =s.trim().split(" ");
        for(int i=0;i<sc.length;i++){
            if(i==sc.length-1){
                return sc[i].length();
            }
        }
        return 0;
    }
}