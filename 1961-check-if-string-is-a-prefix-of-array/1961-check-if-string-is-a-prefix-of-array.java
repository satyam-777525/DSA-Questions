class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String k="";
        for(String word:words){
            if(s.contains(word)){
                k=k+word;
                if(k.equals(s)){
                    return true;
                }
            }
            else{
              return   false;
            }
        }
        return false;
    }
}