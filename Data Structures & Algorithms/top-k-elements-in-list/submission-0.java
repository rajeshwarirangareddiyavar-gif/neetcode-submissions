class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int i:nums){
            h.put(i,h.getOrDefault(i,0)+1);
        }
        ArrayList<Integer>list=new ArrayList<>(h.keySet());
        Collections.sort(list,(a,b)->h.get(b)-h.get(a));
        int[] ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=list.get(i);

        }
        return ans;
        
    }
}
