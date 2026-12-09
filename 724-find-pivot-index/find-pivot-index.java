class Solution {
    public int pivotIndex(int[] nums) {
        int total_sum=0;
        for(int i:nums){
            total_sum+=i;
        }
        int leftsum=0;
        int rightsum=0;
        for(int i=0;i<nums.length;i++){
            if(i==0){
                leftsum=0;
            }else{
                leftsum+=nums[i-1];
            }
            rightsum=total_sum-leftsum-nums[i];
            if(rightsum==leftsum){
                return i;
            }
        }
        return -1;
    }
}