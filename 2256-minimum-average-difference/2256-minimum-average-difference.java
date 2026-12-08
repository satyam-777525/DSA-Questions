class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long first[]=new long[n];
        first[0]=nums[0];
        for(int i=1;i<n;i++){
            first[i]=first[i-1]+nums[i];
        }
        //2 7 10 19 24 27
        long last[]=new long[n];
        last[n-1]=0;
        for(int i=n-2;i>=0;i--){
            last[i]=last[i+1]+nums[i+1];
        }
        //25 20 17 8 3 0
        long avg[]=new long[n];
        for(int i=0;i<n;i++){
            long x=first[i];
            long a=x/(i+1);
            long y=last[i];
            long b=0;
            if(y!=0){
                 b=y/(n-i-1);
            }            
            avg[i]=Math.abs(a-b);

        }
        long min=Long.MAX_VALUE;
        for(long x:avg){
            min=Math.min(min,x);
        }
        for(int i=0;i<n;i++){
            if(avg[i]==min){
                return i;
            }
        }
        return 0;
    }
}