class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
            sb.append(s+"<-->");
        }
      return  sb.toString();

    }

    public List<String> decode(String str) {
        StringBuilder sb = new StringBuilder();
        List<String> list = new ArrayList<>();
        char[] ch = str.toCharArray();
        for(int i=0;i<ch.length-3;i++){
            if(ch[i]=='<' && ch[i+1]=='-' && ch[i+2]=='-' && ch[i+3]=='>'){
                list.add(sb.toString());
                i+=3;
                sb.setLength(0);


            }
            else{
                sb.append(ch[i]);
            }
        }
        return list;
    
    }
}
