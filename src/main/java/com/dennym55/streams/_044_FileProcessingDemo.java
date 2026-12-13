package com.dennym55.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class _044_FileProcessingDemo {

    public static void main(String[] args) throws IOException {

        Path directory = Files.createTempDirectory("streams");
        Path file = directory.resolve("sample.txt");

        Files.write(file, List.of(
                "Java is powerful",
                "Spring Boot is popular",
                "Java supports streams"
        ));

        // Read all lines
        try (var lines = Files.lines(file)) {
            lines.forEach(System.out::println);
        }

        // Filter matching lines
        try (var lines = Files.lines(file)) {
            System.out.println(lines
                    .filter(line -> line.contains("Java"))
                    .toList());
        }

        // Count lines
        try (var lines = Files.lines(file)) {
            System.out.println(lines.count());
        }

        // List immediate directory contents
        try (var paths = Files.list(directory)) {
            paths.map(Path::getFileName)
                    .forEach(System.out::println);
        }

        // Recursively find text files
        try (var paths = Files.walk(directory)) {
            paths.filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".txt"))
                    .map(Path::getFileName)
                    .forEach(System.out::println);
        }

        // Clean up temporary files
        Files.delete(file);
        Files.delete(directory);
    }
}