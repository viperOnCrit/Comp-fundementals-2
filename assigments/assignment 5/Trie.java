public class Trie {
    private final Trie[] wordArray = new Trie[26];
    private boolean isWord = false;
    public void add(String input) {
        Trie n = this;
        input = input.toUpperCase();
        for (int i = 0; i < input.length(); i++) {
            int p = input.charAt(i) - 'A';
            if (n.wordArray[p] == null) {
                n.wordArray[p] = new Trie();
            }
            n = n.wordArray[p];
        }
        n.isWord = true;
    }

    public boolean contains(String input, boolean prefixMode) {
        Trie n = this;
        input = input.toUpperCase();
        int depth = 0;
        for (int i = 0; i < input.length(); i++) {
            int p = input.charAt(i) - 'A';
            if (n.wordArray[p] == null) {
                return  depth == input.length() - 1 && prefixMode;
            }
            n = n.wordArray[p];
            depth++;
        }
        return prefixMode || n.isWord;
    }
}
