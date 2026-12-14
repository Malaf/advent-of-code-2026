
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day6 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_6"));

        System.out.println("Day6");
        System.out.println("Part 1 answer: " + new Day6().solvePartOne(input));
        System.out.println("Part 2 answer: " + Arrays.toString(new Day6().solvePartTwo(input)));
    }

    private int solvePartOne(String input) {
        return findMiddleElement(input);
    }

    private int[] solvePartTwo(String input) {
        return null;
    }

    private int findMiddleElement(String input) {
        Map<Integer, Set<Integer>> graph = extractGraph(input);

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();

        for (Map.Entry<Integer, Set<Integer>> entry: graph.entrySet()) {
            if (entry.getValue().size() == 4) continue;

            queue.add(entry.getKey());
            visited.add(entry.getKey());
        }

        int middleElement = 0;
        while (!queue.isEmpty()) {
            middleElement = queue.remove();

            for (int neighbor : graph.get(middleElement)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return middleElement;
    }

    private Map<Integer, Set<Integer>> extractGraph(String input) {
        Map<Integer, Set<Integer>> list = new HashMap<>();

        for (String row: input.trim().split("\\R")) {
            int indexOfDash = row.indexOf('-');
            int source = Integer.parseInt(row.substring(0, indexOfDash));
            int[] destinations = Arrays.stream(
                    row.substring(indexOfDash + 1).split(",")
            ).mapToInt(Integer::parseInt).toArray();

            list.computeIfAbsent(source, HashSet::new);

            for (int destination: destinations) {
                list.get(source).add(destination);

                list.computeIfAbsent(destination, HashSet::new);
                list.get(destination).add(source);
            }
        }

        return list;
    }
}
