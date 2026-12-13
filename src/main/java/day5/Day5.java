package day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day5 {

    private static List<String> readFileInput() {
        String input = null;
        try {
            input = Files.readString(Path.of("input.txt")).trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        List<String> operations = input.isEmpty()
                ? List.of()
                : List.of(input.split("\\s+"));
        return operations;
    }
}
