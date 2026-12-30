class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        def equal_arr(a, b):
            if len(a) != len(b):
                return False
            for i in range(len(a)):
                if a[i] != b[i]:
                    return False
            return True
        
        k, n = len(s1), len(s2)
        if k > n:
            return False
        s1_map = [0] * 26
        for char in s1:
            s1_map[ord(char) - ord('a')] += 1
        l, r = 0, k-1
        s2_map = [0] * 26
        for i in range(k):
            s2_map[ord(s2[i]) - ord('a')] += 1
        
        while r < n:
            if equal_arr(s1_map, s2_map) == True:
                return True
            s2_map[ord(s2[l]) - ord('a')] -= 1
            l += 1
            r += 1
            if r < n:
                s2_map[ord(s2[r]) - ord('a')] += 1
        return False