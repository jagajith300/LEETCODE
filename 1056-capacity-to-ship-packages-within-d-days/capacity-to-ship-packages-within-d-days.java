class Solution {
    int check(int[] arr,int mid){
        int days=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>mid){
                sum=arr[i];
                days++;
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=Integer.MIN_VALUE;
        int high=0;
        for(var i:weights){
            low=Math.max(low,i);
            high+=i;
        }
        int answer=Integer.MAX_VALUE;
        while(low<=high){
            int mid=low+(high-low)/2;//mid is capacity
            int calc_days=check(weights,mid);
            if(calc_days<=days){
                answer=Math.min(answer,mid);
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return answer;
    }
}