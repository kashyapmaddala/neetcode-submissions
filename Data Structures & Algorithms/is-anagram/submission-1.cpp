class Solution {
public:
    bool isAnagram(string s, string t) {
        if (s.length() != t.length()) {
            return false;
        }
        vector<int> freq_s(26);
        vector<int> freq_t(26);

        for (int i = 0; i < s.length(); i++) {
            freq_s[s.at(i) - 'a']++;
            freq_t[t.at(i) - 'a']++;
        }

        
        
        for (int i = 0; i < 26; i++) {
            if (freq_s[i] != freq_t[i]) {
                return false;
            }
        }
        return true;
    }
};
