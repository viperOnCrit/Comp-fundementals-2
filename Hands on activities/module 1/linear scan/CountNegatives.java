/**
 * Applies the linear scan strategy to counting the number of negative
 * values in an array.
 */
public class CountNegatives {
    /**
     * Returns the number of negative values in the given array.
     */
    public static int countNegatives(int[] a) {
        int neg = 0;
        for (int j : a) {
            if (j < 0) {
                neg = neg + 1;
            }
        }
        return neg;
    }
}