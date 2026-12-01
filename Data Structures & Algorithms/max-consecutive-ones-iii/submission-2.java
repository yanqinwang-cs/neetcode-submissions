class Solution {
    public int longestOnes(int[] nums, int k) {
    int left = 0;
    int zeros = 0;                      // number of zeros in the window left..right
    int max = 0;
    for (int right = 0; right < nums.length; right++) {
        if (nums[right] == 0) {
            zeros++;
        }
        while (zeros > k) {             // too many zeros to flip: shrink from the left
            if (nums[left] == 0) {
                zeros--;
            }
            left++;
        }
        max = Math.max(max, right - left + 1);
    }
    return max;
}
}