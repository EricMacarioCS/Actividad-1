package org.poo.helpers;

import org.poo.App;
import static org.junit.Assert.*;

public class AssertHelper {
  public static void assertAgeEvaluations(App classUnderTest, String expected, int age) {
    String got = classUnderTest.evaluateUserAge("Penta", age);
    assertEquals("Expected: " + expected + " but got: " + got, expected, got);
  }
}
