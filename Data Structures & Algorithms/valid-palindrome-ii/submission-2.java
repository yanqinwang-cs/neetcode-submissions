class Solution {
    public boolean validPalindrome(String s) {
        boolean life = true;
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                if (!this.check(s.substring(left, right)) && !this.check(s.substring(left + 1, right + 1))) {
                    return false;
                }
            }
            left++;
            right--;
                
            
            
        }
        return true;
    }

    private boolean check(String s) {
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}