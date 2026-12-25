class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = piles[0];
        
        for (int num : piles) {
            right = Math.max(right, num);
        }
        int ans = right;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            long curr = 0;
            for (int num : piles) {
                curr += (num - 1) / mid + 1;
            }
            
            if (curr <= h) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
