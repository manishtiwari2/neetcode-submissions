class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        
        for(String str : strs) {
            char[] key = str.toCharArray();
            Arrays.sort(key);
            String curr = new String(key);
            
            if(map.containsKey(curr)) {
                map.get(curr).add(str);
            } else{
                map.put(curr, new ArrayList<>());
                map.get(curr).add(str);
            }
        }
        for(List<String> val : map.values()) {
            ans.add(val);
        }
        
        return ans;
    }
}
