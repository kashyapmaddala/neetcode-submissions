class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        groups = {}
        for string in strs:
            freq = [0] * 26
            for c in string:
                freq[ord(c) - ord('a')] += 1
            freq = tuple(freq)
            if freq not in groups:
                groups[freq] = []
            groups[freq].append(string)
        return [v for k, v in groups.items()] 