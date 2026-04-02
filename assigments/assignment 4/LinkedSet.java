import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Provides an implementation of the Set interface.
 * A doubly-linked list is used as the underlying data structure.
 * Although not required by the interface, this linked list is
 * maintained in ascending natural order. In those methods that
 * take a LinkedSet as a parameter, this order is used to increase
 * efficiency.
 *
 * @author Dean Hendrix (dh@auburn.edu)
 * @author Joey Katz (jak0109@auburn.edu)
 *
 */
public class LinkedSet<T extends Comparable<T>> implements Set<T> {

    //////////////////////////////////////////////////////////
    // Do not change the following three fields in any way. //
    //////////////////////////////////////////////////////////

    /** References to the first and last node of the list. */
    Node front;
    Node rear;

    /** The number of nodes in the list. */
    int size;

    /////////////////////////////////////////////////////////
    // Do not change the following constructor in any way. //
    /////////////////////////////////////////////////////////

    /**
     * Instantiates an empty LinkedSet.
     */
    public LinkedSet() {
        front = null;
        rear = null;
        size = 0;
    }

    //////////////////////////////////////////////////
    // Public interface and class-specific methods. //
    //////////////////////////////////////////////////

    ///////////////////////////////////////
    // DO NOT CHANGE THE TOSTRING METHOD //
    ///////////////////////////////////////
    /**
     * Return a string representation of this LinkedSet.
     *
     * @return a string representation of this LinkedSet
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder result = new StringBuilder();
        result.append("[");
        for (T element : this) {
            result.append(element + ", ");
        }
        result.delete(result.length() - 2, result.length());
        result.append("]");
        return result.toString();
    }

    ///////////////////////////////////
    // DO NOT CHANGE THE SIZE METHOD //
    ///////////////////////////////////
    /**
     * Returns the current size of this collection.
     *
     * @return the number of elements in this collection.
     */
    public int size() {
        return size;
    }

    //////////////////////////////////////
    // DO NOT CHANGE THE ISEMPTY METHOD //
    //////////////////////////////////////
    /**
     * Tests to see if this collection is empty.
     *
     * @return true if this collection contains no elements, false otherwise.
     */
    public boolean isEmpty() {
        return (size == 0);
    }

    /**
     * Ensures the collection contains the specified element. Neither duplicate
     * nor null values are allowed. This method ensures that the elements in the
     * linked list are maintained in ascending natural order.
     *
     * @param element The element whose presence is to be ensured.
     * @return true if collection is changed, false otherwise.
     */
    public boolean add(T element) {
        if (element == null) {
            return false;
        }
        // do a modified contains that will find the pos
        if (size == 0) {
            Node n = new Node(element);
            front = n;
            rear = n;
            size++;
            return true;
        }

        // add item to it's correct spot (asending natural order) of list
        // if less than front, add to front
        if (contains(element)) {
            return false;
        }
        if (front.element.compareTo(element) > 0) {
            Node n = new Node(element);
            Node p = front;
            n.next = p;
            p.prev = n;
            front = n;
            size++;
            return true;
        }
        // if greater than rear, add to rear
        if (rear.element.compareTo(element) < 0) {
            Node n = new Node(element);
            Node p = rear;
            n.prev = p;
            p.next = n;
            rear = n;
            size++;
            return true;
        }

        Node p = front;
        while (p != null) {
            // find where it should go
            int cmp = p.element.compareTo(element);
            // check to make sure element does not exist
            if (cmp == 0) {
                return false;
            }
            if (cmp > 0) {
                Node n = new Node(element);
                // make the new object link to the next one in the list and prev the one before
                n.prev = p.prev;
                p.prev = n;
                n.next = p;
                p = p.prev.prev;
                p.next = n;
                // link next of the item "behind" it to be the new object
                // make the new object link to the next one in the list and prev the one before
                size++;
                return true;
            }
            p = p.next;
        }
        return false;
    }

    /**
     * Ensures the collection does not contain the specified element.
     * If the specified element is present, this method removes it
     * from the collection. This method, consistent with add, ensures
     * that the elements in the linked lists are maintained in ascending
     * natural order.
     *
     * @param element The element to be removed.
     * @return true if collection is changed, false otherwise.
     */
    public boolean remove(T element) {
        // do a modified contains that will find the pos then do delete
        Node p = front;
        while (p != null) {
            if (p.element.compareTo(element) == 0) {
                if (size == 1) {
                    front = null;
                    rear = null;
                    size--;
                    return true;
                }
                if (size == 2) {
                    if (p.next == null) {
                        p = p.prev;
                        p.next = null;
                        rear = p;
                        size--;
                        return true;
                    } else {
                        p = p.next;
                        p.prev = null;
                        front = p;
                        size--;
                        return true;

                    }
                }
                if (p.element.compareTo(front.element) == 0) {
                    p = p.next;
                    p.prev = null;
                    front = p;
                } else if (p.element.compareTo(rear.element) == 0) {
                    p = p.prev;
                    p.next = null;
                    rear = p;
                } else {
                    Node n = p.next;
                    p = p.prev;
                    // change the next of the previous element to skip over it
                    p.next = n;
                    // change the next of the previous element to skip over it
                    n.prev = p;
                }
                size--;
                return true;
            }
            p = p.next;
        }
        return false;
    }

    /**
     * Searches for specified element in this collection.
     *
     * @param element The element whose presence in this collection is to be tested.
     * @return true if this collection contains the specified element, false
     *         otherwise.
     */
    public boolean contains(T element) {
        Node p = front;
        while (p != null) {
            if (p.element.equals(element)) {
                return true;
            }
            if (p.element.compareTo(element) > 1) {
                return false;
            }
            p = p.next;
        }
        return false;
    }

    /**
     * Tests for equality between this set and the parameter set.
     * Returns true if this set contains exactly the same elements
     * as the parameter set, regardless of order.
     *
     * @return true if this set contains exactly the same elements as
     *         the parameter set, false otherwise
     */
    public boolean equals(Set<T> s) {
        Node p = front;
        if (size != s.size()) {
            return false;
        }
        while (p != null) {
            if (!s.contains(p.element)) {
                return false;
            }
            p = p.next;
        }
        return true;
    }

    /**
     * Tests for equality between this set and the parameter set.
     * Returns true if this set contains exactly the same elements
     * as the parameter set, regardless of order.
     *
     * @return true if this set contains exactly the same elements as
     *         the parameter set, false otherwise
     */
    public boolean equals(LinkedSet<T> s) {
        Node p = front;
        if (size != s.size()) {
            return false;
        }
        while (p != null) {
            if (!s.contains(p.element)) {
                return false;
            }
            p = p.next;
        }
        return true;
    }

    /**
     * Returns a set that is the union of this set and the parameter set.
     *
     * @return a set that contains all the elements of this set and the parameter
     *         set
     */
    public Set<T> union(Set<T> s) {
        // check this set for outliers
        Set<T> result = new LinkedSet<T>();
        Node n = front;
        while (n != null) {
            result.add(n.element);
            n = n.next;
        }
        // check paramerter set for outliers
        Iterator<T> itr = s.iterator();
        while (itr.hasNext()) {
            T next = itr.next();
            if (!result.contains(next)) {
                result.add(next);
            }
        }

        return result;
    }

    /**
     * Returns a set that is the union of this set and the parameter set.
     *
     * @return a set that contains all the elements of this set and the parameter
     *         set
     */
    public Set<T> union(LinkedSet<T> s) {
        Set<T> result = new LinkedSet<T>();
        Node n = front;
        while (n != null) {
            result.add(n.element);
            n = n.next;
        }
        Iterator<T> itr = s.iterator();
        while (itr.hasNext()) {
            T next = itr.next();
            if (!result.contains(next)) {
                result.add(next);
            }
        }
        // iterate though "s"
        // if "s.element" is not in result, add it

        // return new set
        return result;
    }

    /**
     * Returns a set that is the intersection of this set and the parameter set.
     * AKA: what elements they both have
     * 
     * @return a set that contains elements that are in both this set and the
     *         parameter set
     */
    public Set<T> intersection(Set<T> s) {
        Node p = front;
        Set<T> result = new LinkedSet<T>();
        while (p != null) {
            if (s.contains(p.element)) {
                result.add(p.element);
            }
            p = p.next;
        }
        return result;
    }

    /**
     * Returns a set that is the intersection of this set and
     * the parameter set.
     * AKA: what elements they both have
     * 
     * @return a set that contains elements that are in both
     *         this set and the parameter set
     */
    public Set<T> intersection(LinkedSet<T> s) {
        Node p = front;
        Set<T> result = new LinkedSet<T>();
        while (p != null) {
            if (s.contains(p.element)) {
                result.add(p.element);
            }
            p = p.next;
        }
        return result;
    }

    /**
     * Returns a set that is the complement of this set and the parameter set.
     * 
     * 
     * @return a set that contains elements that are in this set but not the
     *         parameter set
     */
    public Set<T> complement(Set<T> s) {
        // create a result set
        Set<T> result = new LinkedSet<T>();
        Node n = front;
        while (n != null) {
            if (!s.contains(n.element)) {
                result.add(n.element);
            }
            n = n.next;
        }

        return result;
    }

    /**
     * Returns a set that is the complement of this set and
     * the parameter set.
     *
     * @return a set that contains elements that are in this
     *         set but not the parameter set
     */
    public Set<T> complement(LinkedSet<T> s) {
        Set<T> result = new LinkedSet<T>();
        Node n = front;
        while (n != null) {
            if (!s.contains(n.element)) {
                result.add(n.element);
            }
            n = n.next;
        }

        return result;
    }

    /**
     * Returns an iterator over the elements in this LinkedSet.
     * Elements are returned in ascending natural order.
     *
     * @return an iterator over the elements in this LinkedSet
     */
    public Iterator<T> iterator() {
        return new LinkedIterator();
    }

    /**
     * Returns an iterator over the elements in this LinkedSet.
     * Elements are returned in descending natural order.
     *
     * @return an iterator over the elements in this LinkedSet
     */
    public Iterator<T> descendingIterator() {
        // for .next() start from back
        return new DescLinkedIterator();
    }

    /**
     * Returns an iterator over the members of the power set
     * of this LinkedSet. No specific order can be assumed.
     *
     * @return an iterator over members of the power set
     */
    public Iterator<Set<T>> powerSetIterator() {
        return new PowerSetIterator();
    }

    //////////////////////////////
    // Private utility methods. //
    //////////////////////////////

    // Feel free to add as many private methods as you need.

    ////////////////////
    // Nested classes //
    ////////////////////
    private class LinkedIterator implements Iterator<T> {
        private Node current = front;

        public boolean hasNext() {
            return current != null;
        }

        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T result = current.element;
            current = current.next;
            return result;
        }
    }

    private class DescLinkedIterator implements Iterator<T> {
        private Node current = rear;

        public boolean hasNext() {
            return current != null;
        }

        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T result = current.element;
            current = current.prev;
            return result;
        }

    }

    private class PowerSetIterator implements Iterator<Set<T>> {
        private int count = 0;

        public boolean hasNext() {
            return (count < Math.pow(2, size));

        }

        public Set<T> next() {
            Set<T> result = new LinkedSet<T>();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            // iterate through list to find which should be added
            Node current = front;
            for (int i = 0; i < size; i++) {
                int j = 1 << i;
                if ((count & j) != 0) {
                    result.add(current.element);
                }
                current = current.next;
            }
            count++;
            return result;
        }
    }

    //////////////////////////////////////////////
    // DO NOT CHANGE THE NODE CLASS IN ANY WAY. //
    //////////////////////////////////////////////

    /**
     * Defines a node class for a doubly-linked list.
     */
    class Node {
        /** the value stored in this node. */
        T element;
        /** a reference to the node after this node. */
        Node next;
        /** a reference to the node before this node. */
        Node prev;

        /**
         * Instantiate an empty node.
         */
        public Node() {
            element = null;
            next = null;
            prev = null;
        }

        /**
         * Instantiate a node that containts element
         * and with no node before or after it.
         */
        public Node(T e) {
            element = e;
            next = null;
            prev = null;
        }
    }

}
