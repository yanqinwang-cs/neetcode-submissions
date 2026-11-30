class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        int left = 0, right = nums.length - 1, idx = nums.length - 1;
        while (left <= right) {
            int l = nums[left] * nums[left];
            int r = nums[right] * nums[right];
            if (l <= r) {
                res[idx] = r;
                right--;
            } else {
                res[idx] = l;
                left++;
            }
            idx--;

        }
        return res;
        
    }
}