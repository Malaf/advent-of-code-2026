import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day4 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_4"));

        System.out.println("Day4");
        System.out.println("Part 1 answer: " + new Day4().solvePartOne(input));
        System.out.println("Part 2 answer: " + new Day4().solvePartTwo(input));

    }

    private int solvePartOne(String input) {
        return coutInstructions(input);
    }

    private int solvePartTwo(String input) {
        return coutInstructions(input.trim().replaceAll("\\R", ""));
    }

    private int coutInstructions(String input) {
        String[] barcodes = input.split("\\R");

        int totalInstructions = 0;

        for (String barcode: barcodes) {
            for (int i = 1; i <= barcode.length(); i++) {
                if (isRepeatable(barcode, i)) {
                    totalInstructions += i;
                    break;
                }
            }

        }
        return totalInstructions;
    }

    private boolean isRepeatable(String str, int length) {
        for (int i = 0; i < length; i++) {
            char expected = '?';

            for (int offset = i; offset < str.length(); offset += length) {
                if (str.charAt(offset) == '?') continue;

                if (expected == '?') {
                    expected = str.charAt(offset);
                } else if (expected != str.charAt(offset)) {
                    return false;
                }
            }
        }

        return true;
    }
}
