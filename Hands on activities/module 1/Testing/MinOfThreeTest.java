import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MinOfThreeTest {
    @Test
    public void testMin1(){
        assertEquals(1, MinOfThree.min1(1,2,3));
        assertEquals(1, MinOfThree.min1(1,3,2));
        assertEquals(1, MinOfThree.min1(2,1,3));
        assertEquals(1, MinOfThree.min1(2,3,1));
        assertEquals(1, MinOfThree.min1(3,1,2));
        assertEquals(1, MinOfThree.min1(3,1,2));
        assertEquals(2, MinOfThree.min1(2,2,3));
        assertEquals(2, MinOfThree.min1(3,2,2));
        assertEquals(2, MinOfThree.min1(2,3,2));

    }

    @Test
    public void testMin2(){
        assertEquals(1, MinOfThree.min2(1,2,3));
        assertEquals(1, MinOfThree.min2(1,3,2));
        assertEquals(1, MinOfThree.min2(2,1,3));
        assertEquals(1, MinOfThree.min2(2,3,1));
        assertEquals(1, MinOfThree.min2(3,1,2));
        assertEquals(1, MinOfThree.min2(3,1,2));
        assertEquals(1, MinOfThree.min2(3,2,1));
        assertEquals(2, MinOfThree.min2(2,2,3));
        assertEquals(2, MinOfThree.min2(3,2,2));
        assertEquals(2, MinOfThree.min2(2,3,2));
    }
}
