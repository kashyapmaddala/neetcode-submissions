class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxRate = 1;
        for (int pile : piles) {
            if (pile > maxRate) {
                maxRate = pile;
            }
        }
        int l = 1;
        int r = maxRate;
        int result = maxRate;
        while (l <= r) {
            int k = (l + r) >> 1;
            long totalTime = 0;
            for (int pile : piles) {
                totalTime += Math.ceil(pile * 1.0 / k);
            }
            if (totalTime <= h) {
                if (k < result) {
                    result = k;
                }
                r = k - 1;
            } else {
                l = k + 1;
            }
        }
        return result;
    }
}
