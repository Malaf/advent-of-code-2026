import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day7 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_7"));

        System.out.println("Day7");
        System.out.println("Part 1 answer: " + Arrays.toString(new Day7().solvePartOne(input, "SHOVEL")));
        System.out.println("Part 2 answer: " + new Day7().solvePartTwo(input, "X"));

    }

    private int[] solvePartOne(String input, String target) {
        return find(input, target);
    }

    private int[] solvePartTwo(String input, String target) {
        return null;
    }


    private int[] find(String input, String target) {
        Map<String, String> dependencies = extractDependencies(input);

        return extractCoordinates(target, dependencies);
    }

    private Map<String, String> extractDependencies(String input) {
        Map<String, String> map = new HashMap<>();

        for (String line: input.trim().split("\\R")) {
            String key = line.substring(0, line.indexOf(" "));
            map.put(key, line);
        }

        return map;
    }

    private int[] extractCoordinates(String target, Map<String, String> dependencies) {
        String dependency = dependencies.get(target);

        if (dependency == null) throw new RuntimeException("Stop at " + target);

        if (dependency.contains("is at")) {
            return parseCoordinates(dependency);
        } else if (dependency.contains("from")) {
            String[] parts = dependency.split(" ");
            String from = parts[parts.length - 1];
            int[] diffCoordinates = parseCoordinates(dependency);
            int[] fromCoordinates = extractCoordinates(from, dependencies);
            return new int[]{fromCoordinates[0] + diffCoordinates[0], fromCoordinates[1] + diffCoordinates[1]};
        } else if (dependency.contains("between")) {
            String[] parts = dependency.split(" ");
            String dependencyA = parts[3];
            String dependencyB = parts[5];

            int[] coordinatesA = extractCoordinates(dependencyA, dependencies);
            int[] coordinatesB = extractCoordinates(dependencyB, dependencies);

            return new int[]{
                    (coordinatesA[0] + coordinatesB[0]) / 2,
                    (coordinatesA[1] + coordinatesB[1]) / 2,
            };
        } else {
            throw new RuntimeException("");
        }
    }

    private int[] parseCoordinates(String line) {
        return Arrays.stream(
                line
                        .replaceAll("[^0-9-+,]", "")
                        .split(",")
                )
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
