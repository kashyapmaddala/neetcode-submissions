class Solution {
    private boolean equal_arrs(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int k = s1.length();
        int l = 0;
        int r = k - 1;
        int[] s1_table = new int[26];

        // Create a fixed character frequency table for s1
        for (int i = 0; i < s1.length(); i++) {
            s1_table[s1.charAt(i) - 'a']++;
        }
        // create a rolling frequency table for s2
        // don't create a new one each iteration
        int[] s2_table = new int[26];
        for (int i = 0; i < k; i++) {
            s2_table[s2.charAt(i) - 'a']++;
        }
        while (r < s2.length()) {
            // if the frequency tables are equal, there's an anagram
            if (equal_arrs(s1_table, s2_table)) {
                return true;
            }
            // just decrement the leftmost character's frequency, move l
            // move r, increment the new rightmost character's frequency (if applicable)
            s2_table[s2.charAt(l) - 'a']--;
            l++;
            r++;
            if (r < s2.length()) {
                s2_table[s2.charAt(r) - 'a']++;
            }
        }
        return false;
    }
}
