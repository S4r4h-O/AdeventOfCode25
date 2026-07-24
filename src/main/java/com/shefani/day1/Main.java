package com.shefani.day1;

import com.shefani.InputReader;
import java.io.IOException;

public class Main {

  static void main(String[] args) {

    String input = null;
    try {
      input = InputReader.readAllAsString("/day1/input.txt");
    } catch (IOException e) {
      System.out.println("ERROR: " + e.getMessage());
      System.exit(1);
    }
    //    String[] rotations = {"L68", "L30", "R48", "L5", "R60", "L55", "L1", "L99", "R14", "L82"};

    String[] rotations = input.split(System.lineSeparator());

    int current = 50, count = 0;
    for (String rotation : rotations) {
      char direction = rotation.charAt(0);
      int times = Integer.parseInt(rotation.substring(1));

      switch (direction) {
        case 'R' -> {
          while (times > 0) {
            //            if (current + 1 > 99) {
            //              current = 0;
            //            } else {
            //              current++;
            //            }
            current = (++current) % 100;
            times--;
          }
        }
        case 'L' -> {
          while (times > 0) {
            //            if (current - 1 < 0) {
            //              current = 99;
            //            } else {
            //              current--;
            //            }
            current = (current + 99) % 100;
            times--;
          }
        }
      }

      if (current == 0) count++;
    }
    System.out.println("Password: " + count);
  }
}
