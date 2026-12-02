class Solution {
public:
    vector<int> twoSum(vector<int>& numbers, int target) {
        int left = 0;
        int right = numbers.size() - 1;
        vector<int> pair;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                pair.push_back(left+1);
                pair.push_back(right+1);
                return pair;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        return pair;
    }
};
