class Solution {
    int add_all(List<Integer>arr){
        int sum=0;
        for(var i:arr){
            sum+=i;
        }
        return sum;
    }
    void sum(List<List<Integer>>res,List<Integer>temp,int[] candidates,int n,int target,int i){
        int sum=add_all(temp);
        if(sum==target){
            res.add(new ArrayList(temp));
            return;
        }
        if(i >= n || sum > target){
            return;
        }
        temp.add(candidates[i]);
        sum(res,temp,candidates,n,target,i);
        temp.remove(temp.size()-1);
        sum(res,temp,candidates,n,target,i+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>temp=new ArrayList<>();
        int n=candidates.length;
        sum(res,temp,candidates,n,target,0);
        return res;
    }
}