class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if (k == 0) {
            return false;
        }
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < Math.min(nums.length, k + 1); i++) {
            if (!window.add(nums[i])) {
                return true;
            }
        }
        for (int i = 0; i < nums.length - k - 1; i++) {
            window.remove(nums[i]);
            if (!window.add(nums[i + k + 1])) {
                return true;
            }
        }
        return false;
    }
}