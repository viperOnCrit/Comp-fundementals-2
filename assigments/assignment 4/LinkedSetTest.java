import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class LinkedSetTest {

   LinkedSet<Integer> testSet = new LinkedSet<Integer>();

   @Test
   public void containsTest() {
      testSet.add(1);
      testSet.add(3);
      testSet.add(4);
      System.out.println("add contains passed");
      assert (!testSet.contains(2));
   }

   @Test
   public void removeSizeTest() {
      testSet.add(1);
      testSet.add(2);
      testSet.remove(1);
      assertEquals(1, testSet.size());
   }


   @Test
   public void addRemoveTest() {
      for (int i = 1; i <= 50; i++) {
         assertTrue("fails on " + i, testSet.add(i));
      }
      System.out.println("add1 passed");
      for (int i = 1; i <= 50; i++) {
         assertTrue("fails on" + i, testSet.remove(i));

      }
   }

   @Test
   public void testAdd() {
      assertTrue(testSet.add(4));
      assertTrue(testSet.add(1));
      assertTrue(testSet.add(5));
      assertTrue(testSet.add(3));
      assertFalse(testSet.add(1));
      assertTrue(testSet.add(2));
      assertEquals("[1, 2, 3, 4, 5]", testSet.toString());
   }

   @Test
   public void testUnion() {
      for (int i = 1; i <= 3; i++) {
         testSet.add(i);
      }
      LinkedSet<Integer> testSet2 = new LinkedSet<Integer>();
      for (int i = 1; i <= 3; i++) {
         testSet2.add(i);
      }
      Set<Integer> unionSet = testSet.union(testSet2);
      assertEquals("[1, 2, 3]", unionSet.toString());
   }

}
