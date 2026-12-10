class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer>hash_map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
            hash_map.put(nums[i],i);
       }
       for(int i=0;i<operations.length;i++){
            int old_value=operations[i][0];
            int new_value=operations[i][1];
            int index=hash_map.get(old_value);
            nums[index]=new_value;
            hash_map.put(new_value,index);
       }
       return nums;
    }
}