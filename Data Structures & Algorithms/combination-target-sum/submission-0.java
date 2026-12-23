class Solution {
    static List<List<Integer>> ans;
    static int n;
    
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // Write your code here
        ans = new ArrayList<>(); 
        n = candidates.length;
        solve(0, candidates, target, new ArrayList<>());
        
        return ans;
    }
    static void solve(int idx , int[] nums, int rem, List<Integer> current) {
        if(rem < 0) {
            return;
        }
        if(rem == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i = idx; i < n; i++) {
            
            current.add(nums[i]);
            solve(i, nums, rem-nums[i], current);
            current.remove(current.size() - 1);
        }
    }
}