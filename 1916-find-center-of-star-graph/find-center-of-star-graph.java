class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,ArrayList<Integer>>hm=new HashMap();
        for(int[] edge:edges)
        {
            if(!hm.containsKey(edge[0])){
                hm.put(edge[0],new ArrayList());
            }
            if(!hm.containsKey(edge[1])){
                hm.put(edge[1],new ArrayList());
            }
            hm.get(edge[0]).add(edge[1]);
            hm.get(edge[1]).add(edge[0]);
        }
        int ans=Integer.MIN_VALUE;
        int res=0;
        for(int i:hm.keySet()){
            if(hm.get(i).size()>ans){
                ans=hm.get(i).size();
                res=i;
            }
        }
        return res;
    }
}