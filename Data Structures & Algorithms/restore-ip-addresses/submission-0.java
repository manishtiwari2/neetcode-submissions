class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        int n = s.length();

        if(n < 4 || n > 12) return ans;

        for(int len1 = 1; len1 <= 3; len1++){
            for(int len2 = 1; len2 <= 3; len2++) {
                for(int len3 = 1; len3 <= 3; len3++) {
                    if(len1 + len2 + len3 < n) {
                        String p1 = s.substring(0,len1);
                        String p2 = s.substring(len1, len1 + len2);
                        String p3 = s.substring(len1 + len2, len1 + len2 + len3);
                        String p4 = s.substring(len1 + len2 + len3);

                        if(isValid(p1) && isValid(p2) && isValid(p3) && isValid(p4)) {
                            ans.add(p1 + "." + p2 + "." + p3 + "." + p4);
                        }
                    } 
                }
            }
        }
        return ans;
    }
    public boolean isValid(String part) {
        int len = part.length();

        if(len == 0 || len > 3) {
            return false;
        }

        if(part.charAt(0) == '0' && len > 1) {
            return false;
        }
        if(Integer.parseInt(part) > 255) {
            return false;
        }
        return true;
    }
}
