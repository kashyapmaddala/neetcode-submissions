class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length - 1;
        int water = 0;
        int maxHl = 0;
        int maxHr = 0;
        while (l < r) {
            if (height[r] > maxHr) {
                maxHr = height[r];
            }
            if (height[l] > maxHl) {
                maxHl = height[l];
            }
            if (maxHl < maxHr) {
                water += (maxHl - height[l]);
                l++;
            }
            else {
                water += (maxHr - height[r]);
                r--;
            }
        }
        return water;
    }
}
