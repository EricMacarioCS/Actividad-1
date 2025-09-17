package org.poo;

import org.junit.Test;
import static org.junit.Assert.*;

import static org.poo.helpers.ScannerHelper.checkScannerUse;
import static org.poo.helpers.AssertHelper.assertAgeEvaluations;

public class AppTest {
  private App classUnderTest = new App();

  @Test
  public void scannerIsUsedForName() {
    String result = checkScannerUse("Penta\n", scanner -> classUnderTest.getUserName(scanner));
    assertEquals("Penta", result);
  }

  @Test
  public void scannerIsUsedForAge() {
    Integer result = checkScannerUse("10\n", scanner -> classUnderTest.getUserAge(scanner));
    assertEquals(Integer.valueOf(10), result);
  }

  @Test
  public void ageIsLessThanOne() {
    assertAgeEvaluations(classUnderTest, "Penta no has nacido?", -1);
  }

  @Test
  public void ageIsLessThanEleven() {
    assertAgeEvaluations(classUnderTest, "Penta disfruta tu niñez", 10);
  }

  @Test
  public void ageIsElevenOrGreater() {
    assertAgeEvaluations(classUnderTest, "Penta ya eres un adolescente", 14);
  }

  @Test
  public void ageIsEighteenOrGreater() {
    assertAgeEvaluations(classUnderTest, "Penta ya eres un adulto joven", 21);
  }

  @Test
  public void ageIsTwentyFiveOrGreater() {
    assertAgeEvaluations(classUnderTest, "Penta ya eres un adulto", 35);
  }

  @Test
  public void ageIsSixtyOrGreater() {
    assertAgeEvaluations(classUnderTest, "Penta ya puedes sacar el Inapam", 70);
  }

  @Test
  public void ageIsHundredOrGreater() {
    assertAgeEvaluations(classUnderTest, "Penta eso es medio imposible", 500);
  }
}