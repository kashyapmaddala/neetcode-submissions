class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() <= 1) {
            return s.length();
        }
        Set<Character> unique = new HashSet<>();
        int l = 0;
        int r = 0;
        int max_len = 1;
        while (l < s.length() && r < s.length()) {
            char c = s.charAt(r);
            while (unique.contains(c)) {
                unique.remove(s.charAt(l));
                l++;
            }
            unique.add(c);
            max_len = Math.max(max_len, r - l + 1);
            r++;
        }
        return max_len;
    }
}
