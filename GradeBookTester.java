package jngopnang_lab3;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class GradeBookTester {

   GradeBook g1;
   GradeBook g2;

   @Before
   public void setUp() throws Exception {

      g1 = new GradeBook(5);
      g2 = new GradeBook(5);

      g1.addScore(50);
      g1.addScore(75);

      g2.addScore(60);
      g2.addScore(80);
      g2.addScore(90);
   }

   @After
   public void tearDown() throws Exception {
      g1 = null;
      g2 = null;
   }

   @Test
   public void testAddScore() {

      assertTrue(g1.toString().equals("50.0 75.0 "));
      assertEquals(2, g1.getScoreSize());
   }

   @Test
   public void testSum() {

      assertEquals(125.0, g1.sum(), .001);
      assertEquals(230.0, g2.sum(), .001);
   }

   @Test
   public void testMinimum() {

      assertEquals(50.0, g1.minimum(), .001);
      assertEquals(60.0, g2.minimum(), .001);
   }

   @Test
   public void testFinalScore() {

      assertEquals(75.0, g1.finalScore(), .001);
      assertEquals(170.0, g2.finalScore(), .001);
   }
}