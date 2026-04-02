import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Defines a library of selection methods on Collections.
 *
 * @author jak0109@auburn.edu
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
     * Returns the minimum value in the Collection coll as defined by the
     * Comparator comp. If either coll or comp is null, this method throws an
     * IllegalArgumentException. If coll is empty, this method throws a
     * NoSuchElementException. This method will not change coll in any way.
     *
     * @param coll the Collection from which the minimum is selected
     * @param comp the Comparator that defines the total order on T
     * @return the minimum value in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T min(Collection<T> coll, Comparator<T> comp) {
        if (coll == null || comp == null) {
            throw new IllegalArgumentException("collection is null or empty");
        }
        if(coll.isEmpty()){
            throw new NoSuchElementException();
        }
        Iterator<T> iterator = coll.iterator();
        T min = iterator.next();
        for (T t : coll) {
            if (comp.compare(t, min) < 0)
                min = t;
        }
        return min;
    }

    /**
     * Selects the maximum value in the Collection coll as defined by the
     * Comparator comp. If either coll or comp is null, this method throws an
     * IllegalArgumentException. If coll is empty, this method throws a
     * NoSuchElementException. This method will not change coll in any way.
     *
     * @param coll the Collection from which the maximum is selected
     * @param comp the Comparator that defines the total order on T
     * @return the maximum value in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T max(Collection<T> coll, Comparator<T> comp) {
        if (coll ==null|| comp == null) {
            throw new IllegalArgumentException("collection is null or empty");
        }
        if (coll.isEmpty()){
            throw new NoSuchElementException();
        }
        Iterator<T> iterator = coll.iterator();
        T max = iterator.next();
        for (T t : coll) {
            if (comp.compare(t, max) > 0)
                max = t;
        }
        return max;
    }

    /**
     * Selects the kth minimum value from the Collection coll as defined by the
     * Comparator comp. If either coll or comp is null, this method throws an
     * IllegalArgumentException. If coll is empty or if there is no kth minimum
     * value, this method throws a NoSuchElementException. This method will not
     * change coll in any way.
     *
     * @param coll the Collection from which the kth minimum is selected
     * @param k    the k-selection value
     * @param comp the Comparator that defines the total order on T
     * @return the kth minimum value in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T kmin(Collection<T> coll, int k, Comparator<T> comp) {
        // throw errors
        if (coll == null || comp == null) {
            throw new IllegalArgumentException("collection or comparator is null");
        }
        if (coll.isEmpty()) {
            throw new NoSuchElementException();
        }

        

        // copy collection
        ArrayList<T> sortColl = new ArrayList<>(coll);

        // run sort
        java.util.Collections.sort(sortColl, comp);

        int kIndex = k;
        // find the kmin
        T lastChecked = null;
        for (T i : sortColl) {
            if (lastChecked==null||comp.compare(i, lastChecked) != 0) {
                kIndex--;
                lastChecked = i;
                if (kIndex == 0) {
                    return i;
                }
            }
        }
        throw new NoSuchElementException();
    }

    /**
     * Selects the kth maximum value from the Collection coll as defined by the
     * Comparator comp. If either coll or comp is null, this method throws an
     * IllegalArgumentException. If coll is empty or if there is no kth maximum
     * value, this method throws a NoSuchElementException. This method will not
     * change coll in any way.
     *
     * @param coll the Collection from which the kth maximum is selected
     * @param k    the k-selection value
     * @param comp the Comparator that defines the total order on T
     * @return the kth maximum value in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T kmax(Collection<T> coll, int k, Comparator<T> comp) {
        // throw errors
        if (coll == null || comp == null) {
            throw new IllegalArgumentException("collection or comparator is null");
        }
        if (coll.isEmpty()) {
            throw new NoSuchElementException();
        }

        

        // copy collection
        ArrayList<T> sortColl = new ArrayList<>(coll);

        // sort collection
        java.util.Collections.sort(sortColl, comp);
        java.util.Collections.reverse(sortColl);

        // find kmax
        int kIndex = k;
        T lastChecked = null;
        for (T i : sortColl) {
            if (lastChecked==null||comp.compare(i, lastChecked) != 0) {
                kIndex--;
                lastChecked = i;
                if (kIndex == 0) {
                    return i;
                }
            }
        }
        throw new NoSuchElementException();
    }

    /**
     * Returns a new Collection containing all the values in the Collection coll
     * that are greater than or equal to low and less than or equal to high, as
     * defined by the Comparator comp. The returned collection must contain only
     * these values and no others. The values low and high themselves do not have
     * to be in coll. Any duplicate values that are in coll must also be in the
     * returned Collection. If no values in coll fall into the specified range or
     * if coll is empty, this method throws a NoSuchElementException. If either
     * coll or comp is null, this method throws an IllegalArgumentException. This
     * method will not change coll in any way.
     *
     * @param coll the Collection from which the range values are selected
     * @param low  the lower bound of the range
     * @param high the upper bound of the range
     * @param comp the Comparator that defines the total order on T
     * @return a Collection of values between low and high
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> Collection<T> range(Collection<T> coll, T low, T high,
            Comparator<T> comp) {
        // throw errors
        if (coll == null || comp == null) {
            throw new IllegalArgumentException();
        }
        if (coll.isEmpty()) {
            throw new NoSuchElementException();
        }
        ArrayList<T> collRange = new ArrayList<T>();
        for (T t : coll) {
            if (comp.compare(t, low) >= 0 && comp.compare(t, high) <= 0) {
                collRange.add(t);
            }
        }
        if (collRange.isEmpty()) {
            throw new NoSuchElementException("no items in range");
        }
        return collRange;
    }

    /**
     * Returns the smallest value in the Collection coll that is greater than
     * or equal to key, as defined by the Comparator comp. The value of key
     * does not have to be in coll. If coll or comp is null, this method throws
     * an IllegalArgumentException. If coll is empty or if there is no
     * qualifying value, this method throws a NoSuchElementException. This
     * method will not change coll in any way.
     *
     * @param coll the Collection from which the ceiling value is selected
     * @param key  the reference value
     * @param comp the Comparator that defines the total order on T
     * @return the ceiling value of key in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T ceiling(Collection<T> coll, T key, Comparator<T> comp) {
        if (coll == null || comp == null) {
            throw new IllegalArgumentException();
        }
        if (coll.isEmpty()){
            throw new NoSuchElementException();
        }
        boolean isQualifyingValue = false;
        T maximum = max(coll, comp);
        for (T t : coll) {
            if (comp.compare(t, maximum) <= 0 && comp.compare(t, key) >= 0) {
                maximum = t;
                isQualifyingValue = true;
            }
        }
        if (!isQualifyingValue) {
            throw new NoSuchElementException("no values qualify");
        }
        return maximum;
    }

    /**
     * Returns the largest value in the Collection coll that is less than
     * or equal to key, as defined by the Comparator comp. The value of key
     * does not have to be in coll. If coll or comp is null, this method throws
     * an IllegalArgumentException. If coll is empty or if there is no
     * qualifying value, this method throws a NoSuchElementException. This
     * method will not change coll in any way.
     *
     * @param coll the Collection from which the floor value is selected
     * @param key  the reference value
     * @param comp the Comparator that defines the total order on T
     * @return the floor value of key in coll
     * @throws IllegalArgumentException as per above
     * @throws NoSuchElementException   as per above
     */
    public static <T> T floor(Collection<T> coll, T key, Comparator<T> comp) {
        if (coll == null || comp==null) {
            throw new IllegalArgumentException();
        }
        if(coll.isEmpty()){
            throw new NoSuchElementException();
        }
        boolean isQualifyingValue = false;
        T minimum = min(coll, comp);
        for (T t : coll) {
            if (comp.compare(t, minimum) >= 0 && comp.compare(t, key) <= 0) {
                minimum = t;
                isQualifyingValue = true;
            }
        }
        if (!isQualifyingValue) {
            throw new NoSuchElementException();
        }
        return minimum;
    }

}
