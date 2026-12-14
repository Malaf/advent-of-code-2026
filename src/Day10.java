import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day10 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_10"));

        System.out.println("Day10");
        System.out.println("Part 1 answer: " + new Day10().solvePartOne(input));
        System.out.println("Part 2 answer: " + new Day10().solvePartTwo(input));

    }

    public Long solvePartOne(String input) {
        long multiplication = 1L;

        for (String part: input.trim().split("\\R{2,}")) {
            multiplication *= findFewestPath(part);
        }

        return multiplication;
    }
    public Long solvePartTwo(String input) {
        return null;
    }

    private char[][] extractGrid(String input) {
        return Arrays.stream(input.trim().split("\\R"))
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    private List<int[]> findRobots(char[][] grid) {
        List<int[]> robots = new ArrayList<>();

        int rowWidth = grid.length;
        int columnWidth = grid[0].length;

        for (int i = 0; i < rowWidth; i++) {
            for (int j = 0; j < columnWidth; j++) {
                if (grid[i][j] == '@') {
                    robots.add(new int[]{i, j});
                }
            }
        }

        return robots;
    }

    private int findFewestPath(String input) {
        int totalInstructions = 0;
        int[][] directions = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        char[][] grid = extractGrid(input);

        int rowWidth = grid.length;
        int columnWidth = grid[0].length;

        for (int[] robot: findRobots(grid)) {
            Queue<int[]> queue = new ArrayDeque<>();
            queue.add(robot);

            int countOfInstructions = 0;

            out:
            while (!queue.isEmpty()) {
                countOfInstructions++;
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    int[] cell = queue.remove();

                    int row = cell[0];
                    int column = cell[1];

                    for (int[] direction: directions) {
                        int nextRow = row + direction[0];
                        int nextColumn = column + direction[1];

                        if (nextRow >= 0
                                && nextColumn >= 0
                                && nextRow < rowWidth
                                && nextColumn < columnWidth
                                && grid[nextRow][nextColumn] != '#'
                        ) {
                            if (grid[nextRow][nextColumn] == 'S') {
                                totalInstructions += countOfInstructions;
                                break out;
                            } else if (grid[nextRow][nextColumn] == '.') {
                                queue.add(new int[]{nextRow, nextColumn});
                                grid[nextRow][nextColumn] = '#';
                            }
                        }
                    }

                }
            }
        }

        return totalInstructions;
    }
}