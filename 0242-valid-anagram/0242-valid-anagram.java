class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char[] a=s.toCharArray();
        char[] b=t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        String fr=new String(a).toLowerCase();
        String se=new String(b).toLowerCase();
        if(fr.equals(se)){
            return true;
        }
        else{
            return false;
        }
    }
}