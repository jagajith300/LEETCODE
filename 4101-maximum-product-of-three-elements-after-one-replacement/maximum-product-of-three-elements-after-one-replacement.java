class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i]*=-1;
            }
        }
        long largest=nums[0];
        long second_largest=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>=largest){
                second_largest=largest;
                largest=nums[i];
            }else if(nums[i]<largest&&nums[i]>=second_largest){
                second_largest=nums[i];
            }
        }
        System.out.println(largest);
        System.out.println(second_largest);
        double mod=Math.pow(10,5);
        System.out.println(mod);
        long result=largest*second_largest*(long)mod;
        return result;
    }
}