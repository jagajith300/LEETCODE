class Solution {
    public int secondHighest(String s) {
        int second_largest=Integer.MIN_VALUE;
        int largest=-1;
        for(char ch:s.toCharArray()){
            if(ch>=48&&ch<=57){
                int val=ch-'0';
                System.out.print(val+" ");
                if(val>largest&&val>second_largest){
                    second_largest=largest;
                    largest=val;
                }
                else if(val>second_largest&&val<largest){
                    second_largest=val;
                }
            }
        }
        if(largest==-1&&second_largest==Integer.MIN_VALUE){
            return -1;
        }
        return second_largest;
    }
}