class PrefixTree {
    private Node root;

    private class Node {
        boolean end;
        Node[] child = new Node[26];
    }

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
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
        int index = 0;
        Node curr = root;
        while (index < word.length()) {
            char c = word.charAt(index);
            int i = c - 'a';
            if (curr.child[i] == null) {
                return false;
            }
            curr = curr.child[i];
            index++;
        }
        return curr.end;
    }

    public boolean startsWith(String prefix) {
        int index = 0;
        Node curr = root;
        while (index < prefix.length()) {
            char c = prefix.charAt(index);
            int i = c - 'a';
            if (curr.child[i] == null) {
                return false;
            }
            curr = curr.child[i];
            index++;
        }
        return true;
    }
}
