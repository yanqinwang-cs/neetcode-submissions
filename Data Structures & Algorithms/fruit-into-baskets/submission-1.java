class Solution {
    public int totalFruit(int[] fruits) {
        int total = 0, l = 0, res = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < fruits.length; i++) {
            if (!freq.containsKey(fruits[i])) {
                freq.put(fruits[i], 1);
            } else {
                freq.put(fruits[i], freq.get(fruits[i]) + 1);
            }
            total++;
            while (freq.size() > 2) {
                int remove = fruits[l];
                freq.put(remove, freq.get(remove) - 1);
                if (freq.get(remove) == 0) {
                    freq.remove(remove);
                }
                total--;
                l++;
            }
            res = Math.max(total, res);
            
        }
        return res;
        
    }
}