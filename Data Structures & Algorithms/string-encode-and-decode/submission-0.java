class Solution {

    public String encode(List<String> strs) {
        String res = "";
        for (String str : strs) {
            res += "" + str.length() + "#" + str;
        }
        return res;
    }

    public List<String> decode(String str) {
        List<String> list = new LinkedList<>();
        int i = 0;
        while (i < str.length()) {
            int length = 0;
            while (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                length *= 10;
                length += (str.charAt(i) - '0');
                i++;
            }
            i++;
            list.add(str.substring(i, i + length));
            i += length;
        }
        return list;
    }
}
