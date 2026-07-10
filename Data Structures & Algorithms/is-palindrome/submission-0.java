class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        int st=0;
        int e=n-1;
        while(st<e){
            char sCh=s.charAt(st);
            while(st < e && !((sCh>='a' && sCh<='z')||(sCh>='A' && sCh<='Z')||(sCh>='0' && sCh<='9'))) sCh=s.charAt(++st);
            
            char eCh =s.charAt(e);
            while(e > st && !((eCh>='a' && eCh<='z')||(eCh>='A' && eCh<='Z')||(eCh>='0' && eCh<='9'))) eCh=s.charAt(--e);

            if(toLowerCase(sCh)!=toLowerCase(eCh)) return false;
            st++;
            e--;
        }
        return true;


        
    }
    public static char toLowerCase(char c){
        if(!Character.isUpperCase(c)) return c;
        int val =(c-'A')+'a';
        return (char)val;
    }


}
