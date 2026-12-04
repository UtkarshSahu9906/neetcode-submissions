class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        StringBuilder sb = new StringBuilder();

        for(char c:s.toCharArray()){
               sb=removeIfExist(sb,c);
               max=Math.max(sb.length(),max);
        }
        return max;
        
    }
    public StringBuilder removeIfExist(StringBuilder sb,char c){
        if(sb.indexOf(String.valueOf(c))==-1) return sb.append(c);

        sb.deleteCharAt(0);

        return removeIfExist(sb,c);
    }
}
