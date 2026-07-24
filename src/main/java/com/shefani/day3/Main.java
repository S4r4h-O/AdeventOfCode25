package com.shefani.day3;

import com.shefani.InputReader;
import java.io.IOException;

public class Main {

  static void main(String[] args) {

    String input = null;
    try {
      input = InputReader.readAllAsString("/day3/input.txt");
    } catch (IOException e) {
      System.out.println("ERROR: " + e.getMessage());
      System.exit(1);
    }

    String[] banks = input.split(System.lineSeparator());
    //    String[] banks = {"987654321111111", "811111111111119", "234234234234278",
    // "818181911112111"};

    int sum = 0;
    for (String bank : banks) {

      int len = bank.length(), possibilities = (len * (len - 1)) / 2;
      int[] combinations = new int[possibilities];
      int combinationsIdx = 0;
      for (int i = 0; i < len; i++) {
        for (int j = i + 1; j < len; j++) {
          int num = charToInt(bank.charAt(i)) * 10 + charToInt(bank.charAt(j));
          combinations[combinationsIdx++] = num;
        }
      }

      int joltage = findMax(combinations);
      sum += joltage;
    }
    System.out.println("Sum: " + sum);
  }

  private static int charToInt(char c) {
    // No checks, since the range is 1-9 (never < 48 or > 57)
    return (int) c - 48;
  }

  private static int findMax(int[] array) {
    int max = 0; // safe, since no number in the arrays are < 0
    for (int i : array) {
      max = Math.max(i, max);
    }
    return max;
  }
}
