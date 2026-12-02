class Solution {
public:
    int maxArea(vector<int>& heights) {
        int maxArea = 0;

        int left = 0;
        int right = heights.size() - 1;
        while (left < right) {
            int width = right - left;
            int height = min(heights[left], heights[right]);

            if (width * height > maxArea) {
                maxArea = width * height;
            }
            if (height == heights[left]) {
                left++;
            }
            else {
                right--;
            }
        }
        return maxArea;
    }
};
