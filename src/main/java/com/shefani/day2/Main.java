package com.shefani.day2;

import com.shefani.InputReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

record Range(long start, long end) {

  public Range {
    if (start > end) {
      throw new IllegalArgumentException("Start must not be greater than end");
    }
  }
}

public class Main {

  static void main(String[] args) {
    long runStart = System.currentTimeMillis();

    String input = null;

    try {
      input = InputReader.readAllAsString("/day2/input.txt");
    } catch (IOException e) {
      System.out.println("ERROR: " + e.getMessage());
      System.exit(1);
    }

    String[] rangesSplit = input.split(",");

    Range[] rangesArr = new Range[rangesSplit.length];
    for (int i = 0; i < rangesArr.length; i++) {
      long start = Long.parseLong(rangesSplit[i].split("-")[0]);
      long end = Long.parseLong(rangesSplit[i].split("-")[1]);
      rangesArr[i] = new Range(start, end);
    }

    List<Long> invalidIds = new ArrayList<>();

    for (Range range : rangesArr) {
      processRange(range, invalidIds);
    }

    long sum = 0;
    for (Long invalid : invalidIds) {
      sum += invalid;
    }

    System.out.println("Sum: " + sum);

    long end = System.currentTimeMillis();
    System.out.printf("Took %dms to run", (end - runStart));
  }

  private static void processRange(Range range, List<Long> equalsList) {

    for (long i = range.start(); i <= range.end(); i++) {

      if (i < 11) continue;
      if (repeatsTwice(i)) {
        equalsList.add(i);
      }
    }
  }

  private static boolean repeatsTwice(long number) {

    String numStr = String.valueOf(number);
    int len = numStr.length();
    for (int blockSize = 1; blockSize <= len / 2; blockSize++) {

      if (len % blockSize != 0) continue;

      boolean ok = true;

      String block = numStr.substring(0, blockSize);

      for (int currentBlockStart = blockSize;
          currentBlockStart < len;
          currentBlockStart += blockSize) {
        String currentBlock = numStr.substring(currentBlockStart, currentBlockStart + blockSize);
        if (!currentBlock.equals(block)) {
          ok = false;
          break;
        }
      }

      if (ok) return true;
    }
    return false;
  }
}
