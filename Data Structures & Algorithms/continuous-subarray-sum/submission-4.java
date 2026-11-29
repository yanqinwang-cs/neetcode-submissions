class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        if (nums.length < 2) {
            return false;
        }
        int pref = nums[0];
        Map<Integer, Integer> map = new HashMap<>();
        map.put(pref % k, 0);
        for (int i = 1; i < nums.length; i++) {
            pref += nums[i];
            int key = pref % k;
            if (key == 0) {
                return true;
            }
            if (map.containsKey(key)) {
                if (map.get(key) != i - 1)
                    return true;
            } else {
                map.put(key, i);
            }
        }
        return false;
        
        
    }
}