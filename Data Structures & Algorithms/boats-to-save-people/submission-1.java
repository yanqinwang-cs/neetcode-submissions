class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int l = 0, h = people.length - 1, res = 0;
        while (l <= h) {
            if (people[l] + people[h] <= limit) {
                res++;
                l++;
                h--;
            } else {
                h--;
                res++;
            }
        }
        return res;
        
    }
}