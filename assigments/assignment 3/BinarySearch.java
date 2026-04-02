
import java.util.Comparator;

/**
 * Binary search.
 */
public class BinarySearch {

    /**
     * runs a binary search 
     * READ: runs a sort over the array
     * @param <Key> type of data looked at
     * @param a array to be looked through
     * @param key item to find
     * @param comparator comparator used
     * @return position of item if exist, returns -1 if not in list
     */
    private static <Key> int BinSearch(Key[] a, Key key, Comparator<Key> comparator) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int middle = (left + right) / 2;
            if (comparator.compare(key, a[middle]) < 0) {
                right = middle - 1;
            } else if (comparator.compare(key, a[middle]) > 0) {
                left = middle + 1;
            } else {
                return middle;
            }
        }
        return -1;
    }

    /**
     * Returns the index of the first key in a[] that equals the search key,
     * or -1 if no such key exists. This method throws a NullPointerException
     * if any parameter is null.
     */
    public static <Key> int firstIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null) {
            throw new NullPointerException();
        }
        // run binary search algorithm
        int loc = BinSearch(a, key, comparator);
        if (loc == -1) {
            return -1;
        }
        // check to make sure this is the first index
        for (int i = loc; i >= 0;i--) {
            if (comparator.compare(a[i], key) != 0) {
                return i + 1;
            }
        }
        return 0;
    }

    /**
     * Returns the index of the last key in a[] that equals the search key,
     * or -1 if no such key exists. This method throws a NullPointerException
     * if any parameter is null.
     */
    public static <Key> int lastIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null) {
            throw new NullPointerException();
        }
        // run binary search algorithm
        int loc = BinSearch(a, key, comparator);
        if (loc == -1) {
            return -1;
        }
        // check to make sure this is the last index
        for (int i = loc; i < a.length; i++) {
            if (comparator.compare(a[i], key) != 0) {
                return i - 1;
            }
        }
        return a.length-1;
    }

}
