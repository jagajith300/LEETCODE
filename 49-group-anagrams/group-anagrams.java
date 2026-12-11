class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,LinkedList<String>>hash_map=new HashMap<>();
        for(String word:strs){
            char[] sorted_word=word.toCharArray();
            Arrays.sort(sorted_word);
            String key=new String(sorted_word);
            if(!hash_map.containsKey(key)){
                hash_map.put(key,new LinkedList<>());
            }
            hash_map.get(key).add(word);
        }
        return new ArrayList<>(hash_map.values());
    }
}