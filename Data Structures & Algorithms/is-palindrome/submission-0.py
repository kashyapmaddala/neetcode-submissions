class Solution:
    def isPalindrome(self, s: str) -> bool:
        if len(s) < 2:
            return True

        lower_case_str = s.lower()
        
        characters = "abcdefghijklmnopqrstuvwxyz0123456789"

        first = 0
        last = len(lower_case_str) - 1

        while (first < last):
            print(lower_case_str[first])
            print(lower_case_str[last])
            if lower_case_str[first] not in characters:
                first += 1
                continue
            if lower_case_str[last] not in characters:
                last -= 1
                continue
            if lower_case_str[first] != lower_case_str[last]:
                return False
            else:
                first += 1
                last -= 1
            

        return True