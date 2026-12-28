class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int []d=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                d[l]++;
                if(r+1<d.length){
                    d[r+1]--;
                    
                }
            }
        }
        int c=0;
        int ans=0;
        int len=0;
        for(int i=0;i<n;i++){
            c+=d[i];
            if(c==0){
                len++;
            }
            else{
                ans+=(len+2)/3;
                len=0;
            }
        }
        ans+=(len+2)/3;
        return ans;
    }
}