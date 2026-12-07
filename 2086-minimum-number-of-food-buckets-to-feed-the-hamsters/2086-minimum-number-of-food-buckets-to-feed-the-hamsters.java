class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb=new StringBuilder(hamsters);
        int n=hamsters.length();
        int count=0;
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='H'){
                if(i-1>=0&&sb.charAt(i-1)=='.'&&i+1<n&&sb.charAt(i+1)=='.'){
                    sb.setCharAt(i+1,'F');
                    count++;
                }
                 else if (i-1>=0 &&sb.charAt(i-1)=='F') {
                    continue;
                }

                else if(i+1<n&&sb.charAt(i+1)=='.'){
                    sb.setCharAt(i+1,'F');
                    count++;
                }
                else if(i-1>=0&&sb.charAt(i-1)=='.'){
                    sb.setCharAt(i-1,'F');
                    count++;
                }else{
                    return -1;
                }

            }
        }
        return count;
    }
}