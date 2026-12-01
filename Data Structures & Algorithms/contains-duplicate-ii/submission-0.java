class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if (nums.length < 2) {
            return false;
        }
        for (int i = 1; i < nums.length; i++) {
            int left = i - 1;
            while (left >= 0 && i - left <= k) {
                if (nums[left] == nums[i]) {
                    return true;
                }
                left--;
            }
        }
        return false;
    }
}