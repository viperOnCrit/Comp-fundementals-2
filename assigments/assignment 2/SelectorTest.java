import static org.junit.Assert.assertEquals;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import org.junit.Test;

public class SelectorTest {
    static Comparator<Integer> ascendingInteger = new Comparator<Integer>() {
        public int compare(Integer i1, Integer i2) {
            return i1.compareTo(i2);
        }
    };

    List<Integer> nums1 = Arrays.asList(2, 8, 7, 3, 4);
    List<Integer> nums2 = Arrays.asList(5, 9, 1, 7, 3);
    List<Integer> nums3 = Arrays.asList(8, 7, 6, 5, 4);
    List<Integer> nums4 = Arrays.asList(8, 2, 8, 7, 3, 3, 4);

    @Test
    public void minTest() {
        assertEquals((Integer) 2, Selector.<Integer>min(nums1, ascendingInteger));
        assertEquals((Integer) 1, Selector.<Integer>min(nums2, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>min(nums3, ascendingInteger));
        assertEquals((Integer) 2, Selector.<Integer>min(nums4, ascendingInteger));

    }

    @Test
    public void maxTest() {
        assertEquals((Integer) 8, Selector.<Integer>max(nums1, ascendingInteger));
        assertEquals((Integer) 9, Selector.<Integer>max(nums2, ascendingInteger));
        assertEquals((Integer) 8, Selector.<Integer>max(nums3, ascendingInteger));
        assertEquals((Integer) 8, Selector.<Integer>max(nums4, ascendingInteger));
        
    }

    @Test
    public void kminTest() {
        assertEquals((Integer) 2, Selector.<Integer>kmin(nums1, 1, ascendingInteger));
        assertEquals((Integer) 5, Selector.<Integer>kmin(nums2, 3, ascendingInteger));
        assertEquals((Integer) 8, Selector.<Integer>kmin(nums3, 5, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>kmin(nums4, 3, ascendingInteger));
    }

    @Test
    public void kmaxTest() {
        List<Integer> nums5 = Arrays.asList(-4,-4);
        assertEquals((Integer) 8, Selector.<Integer>kmax(nums1, 1, ascendingInteger));
        assertEquals((Integer) 5, Selector.<Integer>kmax(nums2, 3, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>kmax(nums3, 5, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>kmax(nums4, 3, ascendingInteger));
        Selector.<Integer>kmax(nums5,2,ascendingInteger);
    }

    @Test
    public void rangeTest() {
        List<Integer> range2 = Arrays.asList(5, 3);
        List<Integer> range1 = Arrays.asList(2, 3, 4);
        List<Integer> range3 = Arrays.asList(8, 7, 6, 5, 4);
        List<Integer> range4 = Arrays.asList(7, 3, 3, 4);
        assertEquals(range1, Selector.<Integer>range(nums1, 1, 5, ascendingInteger));
        assertEquals(range2, Selector.<Integer>range(nums2, 3, 5, ascendingInteger));
        assertEquals(range3, Selector.<Integer>range(nums3, 4, 8, ascendingInteger));
        assertEquals(range4, Selector.<Integer>range(nums4, 3, 7, ascendingInteger));
    }

    @Test
    public void ceilingTest() {
        List<Integer> nums5 = Arrays.asList(7);
        assertEquals((Integer) 2, Selector.<Integer>ceiling(nums1, 1, ascendingInteger));
        assertEquals((Integer) 7, Selector.<Integer>ceiling(nums2, 7, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>ceiling(nums3, 0, ascendingInteger));
        assertEquals((Integer) 7, Selector.<Integer>ceiling(nums4, 5, ascendingInteger));
        assertEquals((Integer) 9, Selector.<Integer>ceiling(nums5, 9, ascendingInteger));
    }

    @Test
    public void floorTest() {
        assertEquals((Integer) 4, Selector.<Integer>floor(nums1, 6, ascendingInteger));
        assertEquals((Integer) 1, Selector.<Integer>floor(nums2, 1, ascendingInteger));
        assertEquals((Integer) 8, Selector.<Integer>floor(nums3, 9, ascendingInteger));
        assertEquals((Integer) 4, Selector.<Integer>floor(nums4, 5, ascendingInteger));
    }
}
