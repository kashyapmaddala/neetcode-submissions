class Solution {
public:
    int maxProfit(vector<int>& prices) {
        int maxProfit = 0;
        int l = 0;
        int r = 1;
        while (r < prices.size()) {
            if (l == r) {
                r++;
                continue;
            }
            int profit = prices[r] - prices[l];
            if (profit > 0) {
                r++;
            }
            else {
                l++;
            }
            maxProfit = max(profit, maxProfit);
        }
        return maxProfit;
    }
};
