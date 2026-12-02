class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> maps = new HashMap<>();
        for (String word : strs) {
            int[] freq = new int[26];
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                freq[(c - 'a')]++;
            }
            StringBuilder sb = new StringBuilder();
            for (int k : freq) {
                sb.append("#");
                sb.append(k);
            }
            String key = sb.toString();
            maps.putIfAbsent(key, new LinkedList<>());
            maps.get(key).add(word);
        }
        List<List<String>> vals = new LinkedList<>();
        for (List<String> group : maps.values()) {
            vals.add(group);
        }
        return vals;
    }
}
