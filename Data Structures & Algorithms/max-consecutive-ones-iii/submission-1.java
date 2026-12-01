class Solution {
    public int longestOnes(int[] nums, int k) {
        int[] window = new int[]{0, 0};
        int size = -1;
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            size++;
            if (nums[i] == 0) {
                window[0]++;
            } else {
                window[1]++;
            }
            while (window[0] > k) {
                if (nums[i - size] == 0) {
                    window[0]--;
                    size--;
                } else {
                    window[1]--;
                    size--;
                }
            }
            max = Math.max(max, window[0] + window[1]);

        }

        return max;
    }
}