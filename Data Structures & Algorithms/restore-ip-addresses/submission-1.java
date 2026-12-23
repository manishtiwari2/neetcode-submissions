class Solution {

    List<String> ans;
    int n;

    public List<String> restoreIpAddresses(String s) {

        ans = new ArrayList<>();
        n = s.length();

        if(n < 4 || n > 12) {
            return ans;
        }
        solve(s, 0, new ArrayList<>());
        return ans;
    }
    private void solve(String s, int start, List<String> current){
        if(current.size() == 4) {
            if(start == s.length()) {
                ans.add(String.join(".", current));
            }
            return;
        }
        for(int len = 1; len <= 3; len++) {
            if(start + len > s.length()) {
                break;
            }
            String part = s.substring(start, start + len);

            if(isValid(part)) {
                current.add(part);
                solve(s, start + len, current);
                current.remove(current.size() - 1);
            }
        }
    }
    private boolean isValid(String part) {
        if(part.charAt(0) == '0' && part.length() > 1) {
            return false;
        }
        return Integer.parseInt(part) <= 255;
    }
}