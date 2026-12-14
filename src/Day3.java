import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Day3 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(Paths.get("./inputs/day_3"));

        System.out.println("Day3");
        System.out.println("Part 1 answer: " + new Day3().solvePartOne(input));
        System.out.println("Part 2 answer: " + new Day3().solvePartTwo(input));

    }

    public int solvePartOne(List<String> input) {
        char[][] grid = transformToGrid(input);
        return calculateCountOfSquares(grid, false);
    }

    public int solvePartTwo(List<String> input) {
        char[][] grid = transformToGrid(input);
        return calculateCountOfSquares(grid, true);
    }

    private char[][] transformToGrid(List<String> input) {
        char[][] transformedGrid = new char[input.size()][];
        for (int i = 0; i < input.size(); i++) {
            transformedGrid[i] = input.get(i).toCharArray();
        }

        return transformedGrid;
    }

    private int calculateCountOfSquares(char[][] grid, boolean isRotationIncluded) {
        if (grid.length == 0) return 0;

        int rows = grid.length;
        int columns = grid[0].length;

        if (rows < 2 || columns < 2) return 0;

        int count = 0;

        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < columns - 1; j++) {
                if (grid[i][j] == '.') continue;

                for (int k = j + 1; k < columns; k++) {
                    if (grid[i][k] == '#' && isSquare(grid, i, j, k - j)) {
                        count++;
                    }
                }

                if (isRotationIncluded) {
                    for (int k = i + 1; k < rows - 1; k++) {
                        for (int m = j + 1; m < columns; m++) {
                            if (grid[k][m] == '#' && isRotatedSquare(grid, i, j, k - i, m - j)) {
                                count++;
                            }
                        }
                    }
                }
            }
        }

        return count;
    }

    private boolean isSquare(char[][] grid, int x, int y, int length) {
        int[][] shifts = new int[][]{{0, 0}, {0, length}, {length, length}, {length, 0}};

        for (int[] shift: shifts) {
            int nextX = x + shift[0];
            int nextY = y + shift[1];

            if (nextX >= grid.length || nextY >= grid[0].length || grid[nextX][nextY] != '#') {
                return false;
            }
        }

        return true;
    }

    private boolean isRotatedSquare(char[][] grid, int x, int y, int vectorX, int vectorY) {
        int[][] shifts = new int[][] {{vectorX, vectorY}, {vectorY, -vectorX}, {-vectorX, -vectorY}, {-vectorY, vectorX}};

        for (int[] shift: shifts) {
            x += shift[0];
            y += shift[1];

            if (x < 0 || y < 0 || x >= grid.length || y >= grid[0].length || grid[x][y] != '#') {
                return false;
            }
        }
        return true;
    }
}
