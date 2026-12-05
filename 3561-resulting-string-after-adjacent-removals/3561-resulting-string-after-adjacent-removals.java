class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }else{
                if((s.charAt(i)=='a'&& st.peek()=='z')||(s.charAt(i)=='z'&& st.peek()=='a')){
                    st.pop();
                }else{

                
                int temp=s.charAt(i);
                int temp1=st.peek();
                if(Math.abs(temp-temp1)==1){
                    st.pop();
                }else{
                    st.push(s.charAt(i));
                }
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();

        return new String(sb);
        
    }
}