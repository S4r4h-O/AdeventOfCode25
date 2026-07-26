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

    long sum = 0, batteries = 12;
    for (String bank : banks) {

      //      int len = bank.length(), possibilities = (len * (len - 1)) / 2;
      //      int[] pairs = new int[possibilities];
      //      int pairIdx = 0;
      //      for (int i = 0; i < len; i++) {
      //        for (int j = i + 1; j < len; j++) {
      //          int pair = charToInt(bank.charAt(i)) * 10 + charToInt(bank.charAt(j));
      //          System.out.println("Pair: " + pair);
      //          pairs[pairIdx++] = pair;
      //        }
      //      }
      //      int max = findMax(pairs);
      //      sum += max;

      long maxJoltage = Long.parseLong(maxJoltage(bank, batteries));
      sum += maxJoltage;
    }
    System.out.println("Result = " + sum);
  }

  private static String maxJoltage(String bank, int batteries) {
    int[] chars = bank.chars().toArray();
    int[] charsToInt = charsToInt(chars);
    if (batteries == 1) return String.valueOf(findMax(charsToInt));

    int[] slice = sliceArray(0, charsToInt.length - batteries, charsToInt);
    int firstDigit = findMax(slice);
    int index = bank.indexOf(String.valueOf(firstDigit));
    return firstDigit + maxJoltage(bank.substring(index + 1), batteries - 1);
  }

  private static int charToInt(char c) {
    // No checks, since the range is 1-9 (never < 48 or > 57)
    return (int) c - '0';
  }

  private static int findMax(int[] array) {
    int max = 0; // safe, since no number in the arrays are < 0
    for (int i : array) {
      max = Math.max(i, max);
    }
    return max;
  }

  private static int[] charsToInt(int[] chars) {
    int[] newArr = new int[chars.length];
    for (int i = 0; i < chars.length; i++) {
      newArr[i] = chars[i] - '0';
    }
    return newArr;
  }

  private static int[] sliceArray(int fromIndex, int toIndex, int[] arr) {
    if (fromIndex > toIndex) {
      throw new IllegalArgumentException("fromIndex must not be greater than toIndex");
    }
    int[] newArr = new int[(toIndex - fromIndex) + 1];
    int newArrIdx = 0;
    for (int i = fromIndex; i <= toIndex; i++) {
      newArr[newArrIdx++] = arr[i];
    }
    return newArr;
  }
}
