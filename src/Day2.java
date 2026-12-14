
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Day2 {
    public static void main(String[] args) throws IOException {
        String str = "roygbv";
        String program = Files.readString(Path.of("./inputs/day_2"));

        System.out.println("Day2");
        System.out.println("Part 1 answer: " + new Day2().solvePartOne(str, program));
        System.out.println("Part 2 answer: " + new Day2().solvePartTwo(str, program));
    }

    public int solvePartOne(String str, String program) {
        return calculateDistance(str, program);
    }

    public int solvePartTwo(String str, String program) {
        return calculateDistance(str, rearange(str, program));
    }

    private int calculateDistance(String str, String program) {
        if (program.isEmpty()) return 0;

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < 6; i++) {
            map.put(str.charAt(i), i);
        }

        char prev = str.charAt(0);
        int distance = 0;
        for (int j = 0; j < program.length(); j++) {
            char next = program.charAt(j);

            distance += map.get(prev) < map.get(next)
                    ? map.get(next) - map.get(prev)
                    : map.size() - map.get(prev) + map.get(next);
            prev = next;
        }


        return distance;
    }

    private String rearange(String str, String program) {
        Map<Character, Integer> map = new HashMap<>();

        for (char chr: program.toCharArray()) {
            map.put(chr, map.getOrDefault(chr, 0) + 1);
        }

        StringBuilder builder = new StringBuilder();

        for (int i = 6; i > 0; i--) {
            int index = i % 6;
            char next = str.charAt(index);
            if (map.containsKey(next)) {
                builder.repeat(next, map.get(next));
            }
        }

        return builder.toString();
    }
}
