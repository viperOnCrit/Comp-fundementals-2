import static org.junit.Assert.assertEquals;


import java.util.Comparator;


import org.junit.Test;

public class BinarySearchTest {
    static Comparator<Integer> ascendingInteger = new Comparator<Integer>() {
        public int compare(Integer i1, Integer i2) {
            return i1.compareTo(i2);
        }
    };
    Integer[] a1 = {2, 2, 2, 2, 2, 2, 2, 2};
    Integer[] a2 ={1, 2, 3, 4, 5, 6, 7, 8, 9};

    @Test
    public void binTest1(){

        assertEquals(7, BinarySearch.<Integer>lastIndexOf(a1, 2, ascendingInteger));
        assertEquals(1, BinarySearch.<Integer>lastIndexOf(a2, 2, ascendingInteger));
    }

    @Test
    public void firstIndexOf1(){
        assertEquals(1, BinarySearch.<Integer>firstIndexOf(a2, 2, ascendingInteger));
    }
    @Test
    public void firstIndexOf2(){
        Integer[] a3 ={1, 1, 1, 2, 2, 2, 4, 5, 6, 7};
        assertEquals(3, BinarySearch.<Integer>firstIndexOf(a3, 2, ascendingInteger));
    }
    @Test
    public void firstIndexOf3(){
        Integer[] a4 = {0, 0, 0, 0, 1, 1, 2, 2, 2, 2, 2};
        assertEquals(6, BinarySearch.<Integer>firstIndexOf(a4, 2, ascendingInteger));
    }

}
