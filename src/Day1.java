import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Day1 {
    public static void main(String[] args) throws IOException {
        List<Integer> numbers = Files.readAllLines(Paths.get("./inputs/day_1"))
                .stream()
                .map(Integer::parseInt)
                .toList();

        System.out.println("Day1");
        System.out.println("Part 1 answer: " + new Day1().solvePartOne(numbers));
        System.out.println("Part 2 answer: " + new Day1().solvePartTwo(numbers));

    }

    public int solvePartOne(List<Integer> numbers) {
        return product(numbers, (a, b) -> Integer.compare(a[0], b[0]));
    }

    public int solvePartTwo(List<Integer> numbers) {
        return product(numbers, (a, b) -> Integer.compare(b[0], a[0]));
    }

    private int product(List<Integer> numbers, Comparator<int[]> comparator) {
        Map<Integer, Integer> map = new HashMap<>();
        PriorityQueue<int[]> heap = new PriorityQueue<>(comparator);

        for (int number: numbers) {
            map.put(number, map.getOrDefault(number, 0) + 1);
        }

        map.forEach((number, count) -> {
            heap.add(new int[]{count, number});
            while (heap.size() > 3) {
                heap.poll();
            }
        });

        int product = 1;

        while (!heap.isEmpty()) {
            product *= heap.poll()[1];
        }

        return product;
    }


}
