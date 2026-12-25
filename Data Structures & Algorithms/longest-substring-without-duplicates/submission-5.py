class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        maxlen = 0
        seen = set()
        l = 0
        r = 0
        n = len(s)
        while r < n and l < n:
            c = s[r]
            while seen and c in seen:
                seen.remove(s[l])
                l += 1
            seen.add(s[r])
            maxlen = max(maxlen, r - l + 1)
            r += 1
        return maxlen