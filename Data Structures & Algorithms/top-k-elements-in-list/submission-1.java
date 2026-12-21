
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int i = 0; i < k; i++) {
            int key = 0;
            int val = -1;
            for (int numKey : map.keySet()) {
                int freq = map.get(numKey);
                if (freq > val) {
                    key = numKey;
                    val = freq;
                }
            }
            ans.add(key);
            map.remove(key);
        }
        
        int[] result = new int[k];
        for(int i = 0; i<k; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }
}