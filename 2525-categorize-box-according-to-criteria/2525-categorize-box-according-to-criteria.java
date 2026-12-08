class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {
        long length1=(long) length*width*height;
        boolean Bulky =length1>=1000000000 ||length>=10000 ||width>=10000||height>=10000||mass>=10000  ;
        boolean Heavy=mass>=100;
        String str;
        if(Bulky&&Heavy){
            str ="Both";
        }else if(Bulky&&(!Heavy)){
            str ="Bulky";
        }else if((!Bulky)&&Heavy){
            str ="Heavy";
        }else{
            str ="Neither";
        }
        return str;
    }
}