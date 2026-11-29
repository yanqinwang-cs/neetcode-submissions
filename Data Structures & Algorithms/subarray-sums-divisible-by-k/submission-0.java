class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int prefix = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i];
            int key = prefix % k;
            if (!map.containsKey(key)) {
                map.put(key, 0);
            } else {
                map.put(key, map.get(key) + 1);
            }
            if (key == 0) {
                res++;
            }
            res += map.get(key);
            
            
        }
        return res;
    }
}