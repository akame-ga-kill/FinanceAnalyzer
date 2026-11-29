package org.example;

import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public abstract class DataReader {

    public static List<String> readLines(String source)
            throws IOException {

        if (source.startsWith("https://")
                || source.startsWith("http://")) {

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            URI.create(source).toURL().openStream(),
                            StandardCharsets.UTF_8))) {

                List<String> lines = new ArrayList<>();
                String line;

                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }

                return lines;
            }
        }

        return Files.readAllLines(
                Path.of(source), StandardCharsets.UTF_8);
    }
}