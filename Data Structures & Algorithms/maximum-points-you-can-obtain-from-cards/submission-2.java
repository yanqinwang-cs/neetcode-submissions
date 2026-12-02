class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int res = 0, totalin = 0, n = cardPoints.length, total = 0;
        for (int i = 0; i < n - k; i++) {
            totalin += cardPoints[i];
        }
        for (int i = 0; i < n; i++) {
            total += cardPoints[i];
        }
        res = totalin;
        for (int l = 0; l < k; l++) {
            int r = l + n - k;
            System.out.println("left: " + l);
            System.out.println("right: " + r);
            totalin -= cardPoints[l];
            totalin += cardPoints[r];
            res = Math.min(totalin, res);

        }
        return total - res;

    }
}