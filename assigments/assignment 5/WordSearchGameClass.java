import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.SortedSet;
import java.util.TreeSet;

public class WordSearchGameClass implements WordSearchGame {
    String[] board;
    int boardColSize = 0;
    Trie lexicon = new Trie();

    boolean lexiconCalled = false;

    @Override
    public void loadLexicon(String fileName) {
        if (fileName == null) {
            throw new IllegalArgumentException("fileName is null");
        }
        lexicon = new Trie();
        try (Scanner fR = new Scanner(new File(fileName))) {
            while (fR.hasNextLine()) {
                String[] line = fR.nextLine().split(" ");
                lexicon.add(line[0]);
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("file does not exist");
        }
        lexiconCalled = true;
    }

    @Override
    public void setBoard(String[] letterArray) {
        if (letterArray == null) {
            throw new IllegalArgumentException();
        }

        int square = (int) Math.sqrt(letterArray.length);
        if ((Math.pow(square, 2) != letterArray.length)) {
            throw new IllegalArgumentException("letter array not able to be a square");
        }
        boardColSize = square;
        board = letterArray.clone();
    }

    @Override
    public String getBoard() {
        String result = "";
        for (int i = 0; i < boardColSize; i++) {
            for (int j = 0; j < boardColSize; j++) {
                result += board[(i * boardColSize) + j];
                if (j != boardColSize) {
                    result += " ";
                }
            }
            result += "\n";
        }
        return result;
    }

    @Override
    public SortedSet<String> getAllScorableWords(int minimumWordLength) {
        if (minimumWordLength < 1) {
            throw new IllegalArgumentException("min word length < 1");
        }
        if (!lexiconCalled) {
            throw new IllegalStateException("load lexicon not called first");
        }
        SortedSet<String> set = new TreeSet<>();
        for (int i = 0; i < board.length; i++) {
            ArrayList<Integer> array = new ArrayList<>();
            array.add(i);
            dfS(set, i, minimumWordLength, board[i], array);
        }
        return set;
    }

    @Override
    public int getScoreForWords(SortedSet<String> words, int minimumWordLength) {
        if (minimumWordLength < 1) {
            throw new IllegalArgumentException("min word length < 1");
        }
        if (!lexiconCalled) {
            throw new IllegalStateException("load lexicon not called first");
        }
        int points = 0;
        for (String string : words) {
            if (isValidWord(string) && !isOnBoard(string).isEmpty()) {
                points += Math.max(string.length() - (minimumWordLength - 1), 0);
            }
        }
        return points;
    }

    @Override
    public boolean isValidWord(String wordToCheck) {
        if (wordToCheck == null) {
            throw new IllegalArgumentException(wordToCheck);
        }
        if (!lexiconCalled) {
            throw new IllegalStateException("load lexicon not called first");
        }
        return lexicon.contains(wordToCheck, false);
    }

    @Override
    public boolean isValidPrefix(String prefixToCheck) {
        if (prefixToCheck == null) {
            throw new IllegalArgumentException("prefixToCheck is nulll");
        }
        if (!lexiconCalled) {
            throw new IllegalStateException("load lexicon not called first");
        }
        return lexicon.contains(prefixToCheck, true);
    }

    @Override
    public List<Integer> isOnBoard(String wordToCheck) {
        if (wordToCheck == null) {
            throw new IllegalArgumentException("wordToCheck is nulll");
        }
        if (!lexiconCalled) {
            throw new IllegalStateException("load lexicon not called first");
        }
        for (int i = 0; i < board.length; i++) {
            if (!wordToCheck.startsWith(board[i])) {
                continue;
            }
            ArrayList<Integer> array = new ArrayList<>();
            array.add(i);
            List<Integer> L = dfSB(wordToCheck.substring(board[i].length()), i, array);
            if (L != null) {
                return L;
            }
        }
        return new ArrayList<>();
    }

    private void dfS(SortedSet<String> set, int pos, int minSize, String word, ArrayList<Integer> path) {
        if (isValidWord(word) && word.length() >= minSize) {
            set.add(word);
        }
        int posX = pos % boardColSize;
        int posY = pos / boardColSize;
        for (int i = 0; i < 9; i++) {
            if (i == 4) {
                continue;
            }
            int dX = (i % 3) - 1;
            int dY = (i / 3) - 1;

            if ((posX + dX < 0) || (posX + dX > boardColSize - 1) || (posY + dY < 0)
                    || (posY + dY > boardColSize - 1)) {
                continue;
            }
            int next = pos + dX + (dY * boardColSize);
            if (path.contains(next)) {
                continue;
            }
            String word2 = word + board[next];

            if (isValidPrefix(word2)) {
                path.add(next);
                dfS(set, next, minSize, word2, path);
                path.remove(path.size() - 1);
            }
        }
    }

    private List<Integer> dfSB(String word, int pos, ArrayList<Integer> path) {
        if (word.isEmpty()) {
            return path;
        }
        int posX = pos % boardColSize;
        int posY = pos / boardColSize;
        for (int i = 0; i < 9; i++) {
            if (i == 4) {
                continue;
            }
            int dX = (i % 3) - 1;
            int dY = (i / 3) - 1;

            if ((posX + dX < 0) || (posX + dX > boardColSize - 1) || (posY + dY < 0)
                    || (posY + dY > boardColSize - 1)) {
                continue;
            }
            int next = pos + dX + (dY * boardColSize);
            if (path.contains(next)) {
                continue;
            }
            if (word.startsWith(board[next])) {
                String word2 = word.substring(board[next].length());
                    path.add(next);
                    List<Integer> L = dfSB(word2, next, path);
                    if (L != null) {
                        return L;
                    }
                    path.remove(path.size() - 1);
            }
        }
        return null;
    }
}
