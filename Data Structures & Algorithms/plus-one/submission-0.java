class Solution {
    public int[] plusOne(int[] digits) {
        int len = digits.length;
        boolean all9s = true;
        for (int digit : digits) {
            if (digit != 9) {
                all9s = false;
            }
        }
        if (all9s) {
            int[] ret = new int[digits.length + 1];
            ret[0] = 1;
            return ret;
        }
        int[] ret = Arrays.copyOf(digits, digits.length);
        int idx = ret.length - 1;
        ret[idx] += 1;
        while (idx >= 0 && ret[idx] > 9) {
            ret[idx] -= 10;
            idx--;
            ret[idx]++;
        }
        return ret;
    }
}
