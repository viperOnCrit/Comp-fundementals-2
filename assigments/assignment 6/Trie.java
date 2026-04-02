public class Trie {
    private final Trie[] wordArray = new Trie[27];
    private boolean isWord = false;

    /**
     * adds a word to the trie
     * 
     * @param input word to be added
     */
    public void add(String input) {
        Trie n = this;
        input = input.toUpperCase();
        for (int i = 0; i < input.length(); i++) {
            int p = charToIndex(input.charAt(i));
            if (n.wordArray[p] == null) {
                n.wordArray[p] = new Trie();
            }
            n = n.wordArray[p];
        }
        n.isWord = true;
    }

    /**
     * checks if specificed word is in the trie
     * 
     * @param input word to be check
     * @return if in trie.
     */
    public boolean contains(String input) {
        Trie n = this;
        input = input.toUpperCase();
        for (int i = 0; i < input.length(); i++) {
            int p = charToIndex(input.charAt(i));
            if (n.wordArray[p] == null) {
                return false;
            }
            n = n.wordArray[p];
        }
        return n.isWord;
    }

    /**
     * checks if a prefix is in the Trie
     * 
     * @param input string to be checked
     * @return if input the trie
     */
    public boolean containsPrefix(String input) {
        Trie n = this;
        input = input.toUpperCase();
        int depth = 0;
        for (int i = 0; i < input.length(); i++) {
            int p = charToIndex(input.charAt(i));
            if (n.wordArray[p] == null) {
                return depth == input.length() - 1;
            }
            n = n.wordArray[p];
            depth++;
        }
        return true;
    }

    /**
     * converts a char to int
     * makes dashes return index 26
     * 
     * @param input input char
     * @return converted integer
     */
    private int charToIndex(char input) {
        int index = input - 'A';
        if (index == -20) {
            index = 26;
        }
        return index;

    }
}
