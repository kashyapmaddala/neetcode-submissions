class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        set<int> distinct;
        for (int n : nums) {
            if (distinct.contains(n)) {
                return true;
            }
            distinct.insert(n);
        }
        return false;
    }
};