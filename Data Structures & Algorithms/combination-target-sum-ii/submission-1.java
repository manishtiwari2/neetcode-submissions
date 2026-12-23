class Solution {

    static List<List<Integer>> ans;
    static int n;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ans = new ArrayList<>(); 
        n = candidates.length;
        Arrays.sort(candidates);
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
            if(i > idx && nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] > rem) {
                break;
            }
            current.add(nums[i]);
            solve(i+1, nums, rem-nums[i], current);
            current.remove(current.size() - 1);
        }
    }
}