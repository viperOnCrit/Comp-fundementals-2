import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SelectorTest {
    int[] nums1 = { 2, 8, 7, 3, 4 };
    int[] nums2 = { 5, 9, 1, 7, 3 };
    int[] nums3 = { 8, 7, 6, 5, 4 };
    int[] nums4 = { 8, 2, 8, 7, 3, 3, 4 };

    @Test
    public void minTest() {
        assertEquals(2, Selector.min(nums1));
        assertEquals(1, Selector.min(nums2));
        assertEquals(4, Selector.min(nums3));
        assertEquals(2, Selector.min(nums4));
    }

    @Test
    public void maxTest() {
        assertEquals(8, Selector.max(nums1));
        assertEquals(9, Selector.max(nums2));
        assertEquals(8, Selector.max(nums3));
        assertEquals(8, Selector.max(nums4));
    }

    @Test
    public void kminTest() {
        assertEquals(2, Selector.kmin(nums1, 1));
        assertEquals(5, Selector.kmin(nums2, 3));
        assertEquals(8, Selector.kmin(nums3, 5));
        assertEquals(4, Selector.kmin(nums4, 3));
    }

    @Test
    public void kmaxTest() {
        assertEquals(8, Selector.kmax(nums1, 1));
        assertEquals(5, Selector.kmax(nums2, 3));
        assertEquals(4, Selector.kmax(nums3, 5));
        assertEquals(4, Selector.kmax(nums4, 3));
    }

    @Test
    public void rangeTest() {
        int[] range1 = { 2, 3, 4 };
        int[] range2 = { 5, 3 };
        int[] range3 = { 8, 7, 6, 5, 4 };
        int[] range4 = { 7, 3, 3, 4 };
        assertArrayEquals(range1, Selector.range(nums1, 1, 5));
        assertArrayEquals(range2, Selector.range(nums2, 3, 5));
        assertArrayEquals(range3, Selector.range(nums3, 4, 8));
        assertArrayEquals(range4, Selector.range(nums4, 3, 7));
    }

    @Test
    public void ceilingTest() {
        int[] nums5 = {9,7};
        assertEquals(2, Selector.ceiling(nums1, 1));
        assertEquals(7, Selector.ceiling(nums2, 7));
        assertEquals(4, Selector.ceiling(nums3, 0));
        assertEquals(7, Selector.ceiling(nums4, 5));
        assertEquals(9, Selector.ceiling(nums5, 9));
    }

    @Test
    public void floorTest() {
        assertEquals(4, Selector.floor(nums1, 6));
        assertEquals(1, Selector.floor(nums2, 1));
        assertEquals(8, Selector.floor(nums3, 9));
        assertEquals(4, Selector.floor(nums4, 5));
    }
}
