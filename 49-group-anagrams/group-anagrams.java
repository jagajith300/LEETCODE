class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>hash_map=new HashMap<>();
        for(String str:strs){
            char[] word=str.toCharArray();
            Arrays.sort(word);
            String key=new String(word);
            if(!hash_map.containsKey(key)){
                hash_map.put(key,new LinkedList<>());
            }
            hash_map.get(key).add(str);
        }
        System.out.println(hash_map);
        return new ArrayList<>(hash_map.values());
    }
}