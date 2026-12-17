class Solution {
    void permutations(List<List<Integer>>res,List<Integer>temp,int[] nums,int[] visited,int length){
        if(length==nums.length){
            res.add(new ArrayList(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]==1){
                continue;
            }
            visited[i]=1;
            temp.add(nums[i]);
            permutations(res,temp,nums,visited,length+1);
            visited[i]=0;
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>temp=new ArrayList<>();
        int[] visited=new int[nums.length];
        int length=0;
        permutations(res,temp,nums,visited,0);
        return res;
    }
}