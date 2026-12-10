class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int op[]:operations){
            if(set.contains(op[0])&&!set.contains(op[1])){
                int x=map.get(op[0]);
                nums[x]=op[1];
                set.remove(op[0]);
                set.add(op[1]);
                map.put(op[1],x);
            }
        }
        return nums;
    }
}