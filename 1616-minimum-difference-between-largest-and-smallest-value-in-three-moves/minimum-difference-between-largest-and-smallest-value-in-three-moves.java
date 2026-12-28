class Solution {
    public int minDifference(int[] nums) {
        if(nums.length<=4){
            return 0;
        }
        Arrays.sort(nums);
        //[1,5,0,10,14]
        //[0,1,5,10,14]
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<4;i++){
            ans=Math.min(ans,nums[nums.length-4+i]-nums[i]);
        }
        // ans=nums[right]-nums[left];
        return ans;
    }
}