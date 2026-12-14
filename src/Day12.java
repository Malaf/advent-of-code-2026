import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day12 {
    public static void main() throws IOException {
        String input = Files.readString(Path.of("./inputs/day_12"));

        System.out.println("Day12");
        System.out.println("Part 1 answer: " + new Day12().solvePartOne(input));
    }

    private Long solvePartOne(String input) {
        return null;
    }
}