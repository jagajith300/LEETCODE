class Solution {
    public int split(int[] nums,int mid,int[] pre){
        int co=1;
        int cs=0;
        for(int i=0;i<nums.length;i++){
            cs+=nums[i];
            if(cs>mid){
                cs=nums[i];
                co++;
            }
        }
        return co;
    }
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int lo=0;
        int hi=0;
        int[] pre=new int[n];
        for(int i=0;i<n;i++){
            hi+=nums[i];
            lo=Math.max(lo,nums[i]);
        }int ans=0;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            int co=split(nums,mid,pre);
            if(co==k) ans=Math.max(ans,mid);
            if(co<=k){
                hi=mid-1;
            }else{
                lo=mid+1;
            }
        }return lo;
    }
}