class Solution {
    public int minDeletion(String s, int k) {
        ArrayList<Integer> res=new ArrayList<>();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int x:map.values()){
            res.add(x);
        }
        int ans=0;
         Collections.sort(res, Collections.reverseOrder());
        for(int i=0+k;i<res.size();i++){
           ans+= res.get(i);
        }
        return ans;
    }
}