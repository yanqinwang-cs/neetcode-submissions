class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0, l = 0, r = 0;
        while (r < nums.length) {
            if (nums[l] == 1) {
                r = l;
                while (r < nums.length && nums[r] == 1) {
                    r++;
                }
                max = Math.max(max, r - l);
                l = r;
            } else {
                r++;
                l++;
            }
        }
        return max;
        
    }
}