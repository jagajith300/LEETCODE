class Solution {
    public int maximumProduct(int[] nums) {
        
        // int product=Integer.MIN_VALUE;
        Arrays.sort(nums);
        int n=nums.length;
        int p=0;
        while(p+1<n&&nums[p]<0){
            p++;
        }
        int product=1;
        System.out.println(Arrays.toString(nums));
        if(p==n-1&&nums[p]<0){
            product=nums[n-1]*nums[n-2]*nums[n-3];
            return product;
        }else{
            product=Math.max(nums[0]*nums[1]*nums[n-1],nums[n-1]*nums[n-2]*nums[n-3]);
        }
        return product;
    }
}