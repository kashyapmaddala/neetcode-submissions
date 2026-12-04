class WordDictionary {
    private Node root;

    private class Node {
        boolean end;
        Node[] child = new Node[26];
    }

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        int index = 0;
        Node curr = root;
        while (index < word.length()) {
            char c = word.charAt(index);
            int i = c - 'a';
            if (curr.child[i] == null) {
                curr.child[i] = new Node();
            }
            curr = curr.child[i];
            index++;
        }
        curr.end = true;
    }

    public boolean search(String word) {
        return searchFromRoot(word, 0, root);
    }

    public boolean searchFromRoot(String word, int j, Node root) {
        if (root == null) {
            return j >= word.length();
        }
        Node curr = root;
        for (int i = j; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c == '.') {
                for (Node ch : curr.child) {
                    if (ch != null && searchFromRoot(word, i + 1, ch)) {
                        return true;
                    }
                }
                return false;
            }
            else {
                int idx = c - 'a';
                if (curr.child[idx] == null) {
                    return false;
                }
                curr = curr.child[idx];
            }
        }
        return curr.end;
    }
}