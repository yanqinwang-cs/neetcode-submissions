class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        if (p.length() > s.length()) {
            return res;
        }
        int[] check = new int[26];
        int[] scheck = new int[26];
        for (int i = 0; i < p.length(); i++) {
            check[p.charAt(i) - 'a']++;
            scheck[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(check, scheck)) {
            res.add(0);
        }
        //System.out.println("p array is: " + Arrays.toString(check));
        for (int l = 0; l < s.length() - p.length(); l++) {
            //System.out.println("s array is: " + Arrays.toString(scheck));
            int r = l + p.length();
            scheck[s.charAt(l) - 'a']--;
            scheck[s.charAt(r) - 'a']++;
            if (Arrays.equals(check, scheck)) {
                res.add(l + 1);
            }
        }
        return res;

    }
}
