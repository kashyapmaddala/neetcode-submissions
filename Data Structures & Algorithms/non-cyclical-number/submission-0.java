class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        while (n > 1) {
            int squareSum = 0;
            int temp = n;
            while (temp > 0) {
                int digit = temp % 10;
                squareSum += (digit * digit);
                temp /= 10;
            }

            if (!seen.contains(squareSum)) {
                seen.add(squareSum);
            }
            else {
                return false;
            }
            n = squareSum;
        }

        return true;
    }
}
