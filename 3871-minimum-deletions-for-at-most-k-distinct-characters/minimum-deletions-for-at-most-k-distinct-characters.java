class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(var ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int d=0;
        for(int i:freq){
            if(i>0){
                d++;
            }
        }
        int ans=0;
        int deletions=d-k;
        Arrays.sort(freq);
        for(int i=0;i<26-k;i++){
            ans+=freq[i];
        }
        return ans;
    }
}