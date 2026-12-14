import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Day9 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_9"));

        System.out.println("Day9");
        System.out.println("Part 1 answer: " + new Day9().solvePartOne(input));
        System.out.println("Part 2 answer: " + new Day9().solvePartTwo(input));

    }

    public Long solvePartOne(String input) {
        char[][] grid = extractGrid(input);
        repair(grid);
        return calculation(grid);
    }

    public Long solvePartTwo(String input) {
        return null;
    }

    private long calculation(char[][] grid) {
        long sum = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '.' || grid[i][j] == '#') continue;

                int base = switch (grid[i][j]) {
                    case '|' -> 2;
                    case '-' -> 3;
                    case 'F' -> 5;
                    case '7' -> 7;
                    case 'L' -> 11;
                    case 'J' -> 13;
                    default -> 0;
                };

                long factor = 1 + i + j * 1000L;
                sum += base * factor;
            }
        }

        return sum;
    }

    private void repair(char[][] grid) {
        //# - skip
        //. - ?
        //| - above + below
        //- - left + right
        //F - below + right
        //7 - below + left
        //L - above + right
        //J - above + left
        List<Character> connectionFromTop = List.of('|', 'F', '7');
        List<Character> connectionFromRight = List.of('-', '7', 'J');
        List<Character> connectionFromBelow = List.of('|', 'L', 'J');
        List<Character> connectionFromLeft = List.of('-', 'F', 'L');

        boolean updated;

        do {
            updated = false;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[i].length; j++) {
                    if (grid[i][j] != '.') continue;
                    boolean top = false, right = false, below = false, left = false;
                    Character[] damaged = new Character[]{Character.MIN_VALUE, Character.MIN_VALUE, Character.MIN_VALUE, Character.MIN_VALUE};

                    if (i > 0) {
                        top = connectionFromTop.contains(grid[i - 1][j]);
                        damaged[0] = grid[i - 1][j];
                    }

                    if (j > 0) {
                        left = connectionFromLeft.contains(grid[i][j - 1]);
                        damaged[1] = grid[i][j - 1];
                    }

                    if (i < grid.length - 1) {
                        below = connectionFromBelow.contains(grid[i + 1][j]);
                        damaged[2] = grid[i + 1][j];
                    }

                    if (j < grid[i].length - 1) {
                        right = connectionFromRight.contains(grid[i][j + 1]);
                        damaged[3] = grid[i][j + 1];
                    }

                    long countOfConnections = Stream.of(top, left, right, below)
                            .filter(connection -> connection)
                            .count();

                    long countOfDamaged = Arrays.stream(damaged)
                            .filter(chr -> chr == '.')
                            .count();

                    if (countOfConnections == 2) {
                        defineConnection(grid, i, j, top, right, below, left);
                        updated = true;
                    } else if (countOfConnections == 1 && countOfDamaged == 1 || countOfConnections == 0 && countOfDamaged == 2) {
                        defineConnection(grid, i, j, top || damaged[0] == '.', right || damaged[3] == '.', below || damaged[2] == '.', left || damaged[1] == '.');
                        updated = true;
                    }

                }
            }
        } while (updated);
    }

    private void defineConnection(char[][] grid, int i, int j, boolean top, boolean right, boolean below, boolean left) {
        if (top && right) {
            grid[i][j] = 'L';
        } else if (top && below) {
            grid[i][j] = '|';
        } else if (top && left) {
            grid[i][j] = 'J';
        } else if (right && below) {
            grid[i][j] = 'F';
        } else if (right && left) {
            grid[i][j] = '-';
        } else if (below && left) {
            grid[i][j] = '7';
        }
    }

    private char[][] extractGrid(String input) {
        String[] rows = input.trim().split("\\R");
        char[][] grid = new char[rows.length][];

        for (int i = 0; i < rows.length; i++) {
            grid[i] = rows[i].toCharArray();
        }

        return grid;
    }
}
