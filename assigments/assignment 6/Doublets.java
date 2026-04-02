import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.TreeSet;

/**
 * Provides an implementation of the WordLadderGame interface.
 *
 * @author Joseph Katz (jak0109@auburn.edu)
 */
public class Doublets implements WordLadderGame {
    int lexiconSize = 0;
    Trie lexicon = new Trie();
    int alphapbetSize = 26;
    // The word list used to validate words.
    // Must be instantiated and populated in the constructor.
    /////////////////////////////////////////////////////////////////////////////
    // DECLARE A FIELD NAMED lexicon HERE. THIS FIELD IS USED TO STORE ALL THE //
    // WORDS IN THE WORD LIST. YOU CAN CREATE YOUR OWN COLLECTION FOR THIS //
    // PURPOSE OF YOU CAN USE ONE OF THE JCF COLLECTIONS. SUGGESTED CHOICES //
    // ARE TreeSet (a red-black tree) OR HashSet (a closed addressed hash //
    // table with chaining).
    /////////////////////////////////////////////////////////////////////////////

    /**
     * Instantiates a new instance of Doublets with the lexicon populated with
     * the strings in the provided InputStream. The InputStream can be formatted
     * in different ways as long as the first string on each line is a word to be
     * stored in the lexicon.
     */
    public Doublets(InputStream in) {
        try {
            Scanner s = new Scanner(new BufferedReader(new InputStreamReader(in)));
            while (s.hasNext()) {
                String str = s.next();

                if (!lexicon.contains(str)) {
                    lexicon.add(str);
                    lexiconSize++;
                }
                s.nextLine();
            }
            in.close();
        } catch (java.io.IOException e) {
            System.err.println("Error reading from InputStream.");
            System.exit(1);
        }
    }

    @Override
    public int getWordCount() {
        return lexiconSize;
    }

    @Override
    public boolean isWord(String str) {
        return lexicon.contains(str);
    }

    @Override
    public int getHammingDistance(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return -1;
        }
        int hammingCount = 0;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                hammingCount++;
            }
        }
        return hammingCount;
    }

    @Override
    public List<String> getNeighbors(String word) {
        List<String> neighborsList = new ArrayList<String>();
        word = word.toUpperCase();
        for (int i = 0; i < word.length(); i++) {
            for (int j = 0; j < alphapbetSize; j++) {

                char[] tempWord = word.toCharArray();
                tempWord[i] = (char) ((char) j + 65);
                String tempWordString = String.valueOf(tempWord);

                if (word.equals(tempWordString)) {
                    continue;
                }
                if (isWord(tempWordString)) {
                    neighborsList.add(tempWordString.toLowerCase());
                }
            }
        }
        return neighborsList;
    }

    @Override
    public boolean isWordLadder(List<String> sequence) {
        Iterator<String> itr = sequence.iterator();
        if (!itr.hasNext()) {
            return false;
        }
        String wordPrev = itr.next();
        if (!isWord(wordPrev)) {
            return false;
        }
        while (itr.hasNext()) {
            String word = itr.next();
            if (!isWord(word) || getHammingDistance(word, wordPrev) != 1) {
                return false;
            }
            wordPrev = word;
        }
        return true;
    }

    @Override
    public List<String> getMinLadder(String start, String end) {
        // edge cases
        if (start.equals(end)) {
            return Arrays.asList(start);
        }
        if (getHammingDistance(start, end) == -1) {
            return new ArrayList<>();
        }
        Deque<Node> queue = new ArrayDeque<Node>();
        TreeSet<String> seen = new TreeSet<>();

        // make new list
        queue.add(new Node(start, null));
        while (!queue.isEmpty()) {
            Node node = queue.remove();
            if (seen.contains(node.value)) {
                continue;
            }

            // System.out.printf("%s %s%n",lastWord,path);

            seen.add(node.value);

            // add current word to the list
            List<String> neighbors = getNeighbors(node.value);
            for (String string : neighbors) {
                if (seen.contains(string)) {
                    continue;
                }
                if (string.equals(end)) {
                    ArrayList<String> result = new ArrayList<>();
                    node = new Node(end, node);
                    while (node != null) {
                        result.add(0, node.value);
                        node = node.next;
                    }
                    return result;
                }

                queue.add(new Node(string, node));
            }
            // remove word from the list
        }

        return new ArrayList<String>();

    }

    public class Node {
        String value = "";
        Node next = null;

        public Node(String value, Node next) {
            this.value = value;
            this.next = next;
        }

    }
}
