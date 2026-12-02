class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> right(n, 1);
        vector<int> left(n, 1);
        vector<int> result(n);

        for (int i = 1; i < nums.size(); ++i) {
            left[i] = left[i-1] * nums[i-1];
        }
        for (int i =  nums.size() - 2; i >= 0; --i) {
            right[i] = right[i+1] * nums[i+1];
        }

        for (int i = 0; i < nums.size(); ++i) {
            result[i] = left[i] * right[i];
        } 
        return result;
    }
};
