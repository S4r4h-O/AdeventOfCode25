package com.shefani;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class InputReader {

  private InputReader() {}

  public static String readAllAsString(String resource) throws IOException {

    InputStream is = InputReader.class.getResourceAsStream(resource);

    if (is == null) {
      throw new IOException("Input resource not found: " + resource);
    }

    try (BufferedReader reader =
        new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
      return reader.readAllAsString();
    }
  }
}
