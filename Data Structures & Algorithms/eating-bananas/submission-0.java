class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxRate = 1;
        for (int count : piles) {
            maxRate = Math.max(maxRate, count);
        }

        int k = 0;
        int left = 1;
        int right = maxRate;
        int result = maxRate;
        while (left <= right) {
            k = (left + right) / 2;

            long totalTime = 0;
            for (int count: piles) {
                totalTime += (int) Math.ceil(count * 1.0 / k);
            }
            if (totalTime > h) {
                left = k + 1;
            }
            else {
                result = k;
                right = k - 1;
            }
        }
        return result;
    }
}
