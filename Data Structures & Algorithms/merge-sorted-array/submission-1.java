class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int fill = m + n - 1, first = m - 1, second = n - 1;
        while (second >= 0 && first >= 0) {
            if (nums1[first] > nums2[second]) {
                nums1[fill] = nums1[first];
                first--;
            } else {
                nums1[fill] = nums2[second];
                second--;
            }
            fill--;
        }
        if (second >= 0) {
            for (int i = 0; i < second + 1; i++) {
                nums1[i] = nums2[i];
            }
        } 
        
        
    }
}