import java.util.Arrays;

/**
 * Defines a library of selection methods
 * on arrays of ints.
 *
 * @author jak0109@auburn.edu
 * @author Dean Hendrix (dh@auburn.edu)
 * @version 8/24
 *
 */
public final class Selector {

    /**
     * Can't instantiate this class.
     *
     * D O N O T C H A N G E T H I S C O N S T R U C T O R
     *
     */
    private Selector() {
    }

    /**
     * Selects the minimum value from the array a. This method
     * throws IllegalArgumentException if a is null or has zero
     * length. The array a is not changed by this method.
     */
    public static int min(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException();
        }

        int minimum = a[0];
        for (int i = 1; i < a.length; i++) {
            if (minimum > a[i]) {
                minimum = a[i];
            }
        }
        return minimum;
    }

    /**
     * Selects the maximum value from the array a. This method
     * throws IllegalArgumentException if a is null or has zero
     * length. The array a is not changed by this method.
     */
    public static int max(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException();
        }

        int maximum = a[0];
        for (int i = 1; i < a.length; i++) {
            if (maximum < a[i]) {
                maximum = a[i];
            }
        }
        return maximum;
    }

    /**
     * Selects the kth minimum value from the array a. This method
     * throws IllegalArgumentException if a is null, has zero length,
     * or if there is no kth minimum value. Note that there is no kth
     * minimum value if k < 1, k > a.length, or if k is larger than
     * the number of distinct values in the array. The array a is not
     * changed by this method.
     * 
     */
    public static int kmin(int[] a, int k) {
        if (a == null || a.length == 0 || k < 1 || k > a.length) {
            throw new IllegalArgumentException();
        }

        int[] sortedNums = Arrays.copyOf(a, a.length);
        Arrays.sort(sortedNums);
        int kIndex = k;
        int lastChecked = 0;
        for (int i = 0; i < sortedNums.length; i++) {
            if (sortedNums[i] != lastChecked) {
                kIndex--;
                lastChecked = sortedNums[i];
                if (kIndex == 0) {
                    return sortedNums[i];
                }

            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Selects the kth maximum value from the array a. This method
     * throws IllegalArgumentException if a is null, has zero length,
     * or if there is no kth maximum value. Note that there is no kth
     * maximum value if k < 1, k > a.length, or if k is larger than
     * the number of distinct values in the array. The array a is not
     * changed by this method.
     */
    public static int kmax(int[] a, int k) {
        if (a == null || a.length == 0 || k < 1 || k > a.length) {
            throw new IllegalArgumentException();
        }

        int[] sortedNums = Arrays.copyOf(a, a.length);
        Arrays.sort(sortedNums);
        int kIndex = k;
        int lastChecked = 0;
        for (int i = sortedNums.length - 1; i >= 0; i--) {
            if (sortedNums[i] != lastChecked) {
                kIndex--;
                lastChecked = sortedNums[i];
                if (kIndex == 0) {
                    return sortedNums[i];
                }
            }

        }
        throw new IllegalArgumentException();
    }

    /**
     * Returns an array containing all the values in a in the
     * range [low..high]; that is, all the values that are greater
     * than or equal to low and less than or equal to high,
     * including duplicate values. The length of the returned array
     * is the same as the number of values in the range [low..high].
     * If there are no qualifying values, this method returns a
     * zero-length array. Note that low and high do not have
     * to be actual values in a. This method throws an
     * IllegalArgumentException if a is null or has zero length.
     * The array a is not changed by this method.
     */
    public static int[] range(int[] a, int low, int high) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException();
        }

        // python could do this way easier
        int[] list = {};
        for (int i : a) {
            if (i >= low && i <= high) {
                list = Arrays.copyOf(list, list.length + 1);
                list[list.length - 1] = i;
            }
        }
        return list;
    }

    /**
     * Returns the smallest value in a that is greater than or equal to
     * the given key. This method throws an IllegalArgumentException if
     * a is null or has zero length, or if there is no qualifying
     * value. Note that key does not have to be an actual value in a.
     * The array a is not changed by this method.
     */
    public static int ceiling(int[] a, int key) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException();
        }
        boolean isQualifyingValue = false;
        int minimum = max(a);
        for (int i = 0; i < a.length; i++) {
            if (minimum >= a[i] && a[i] >= key) {
                minimum = a[i];
                isQualifyingValue = true;
            }
        }
        if (!isQualifyingValue) {
            throw new IllegalArgumentException("no values qualify");
        }
        return minimum;
    }

    /**
     * Returns the largest value in a that is less than or equal to
     * the given key. This method throws an IllegalArgumentException if
     * a is null or has zero length, or if there is no qualifying
     * value. Note that key does not have to be an actual value in a.
     * The array a is not changed by this method.
     */
    public static int floor(int[] a, int key) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException();
        }

        boolean isQualifyingValue = false;
        int maximum = min(a);
        for (int i = 0; i < a.length; i++) {
            if (maximum <= a[i] && a[i] <= key) {
                maximum = a[i];
                isQualifyingValue = true;
            }
        }
        if (!isQualifyingValue) {
            throw new IllegalArgumentException();
        }
        return maximum;
    }

}
