class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        money = [amount + 1] * (amount + 1)
        money[0] = 0
        for i in range(1, amount + 1):
            for c in coins:
                if i - c >= 0:
                    money[i] = min(money[i], 1 + money[i - c])

        return money[amount] if money[amount] != amount + 1 else -1