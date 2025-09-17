package org.poo.helpers;

import java.util.Scanner;
import java.io.ByteArrayInputStream;
import java.util.function.Function;

public class ScannerHelper {
  public static <T> T checkScannerUse(String input, Function<Scanner, T> getter) { 
      Scanner mockScanner = new Scanner(new ByteArrayInputStream(input.getBytes()));
      return getter.apply(mockScanner);
  }
}
