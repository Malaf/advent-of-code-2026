import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day5 {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_5"));

        System.out.println("Day5");
        System.out.println("Part 1 answer: " + new Day5().solvePartOne(input));
        System.out.println("Part 2 answer: " + new Day5().solvePartTwo(input));
    }

    private int solvePartOne(String input) {
        return calculateAtMostThree(input);
    }

    private int solvePartTwo(String input) {
        return calculateMaximum(input);
    }

    private int calculateMaximum(String input) {
        int total = 0;

        Set<Integer> set = new HashSet<>();
        List<String> buttons = extractButtons(input);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(0);

        while (!queue.isEmpty()) {
            int number = queue.remove();

            for (String button: buttons) {
                int nextNumber = calculate(number, button);
                if (nextNumber <= 9999 && !set.contains(nextNumber)) {
                    set.add(nextNumber);
                    queue.add(nextNumber);
                    total += nextNumber;
                }
            }
        }

        return total;
    }

    private int calculateAtMostThree(String input) {
        int total = 0;

        List<String> buttons = extractButtons(input);
        Set<Integer> set = new HashSet<>();

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        int count = 0;

        while (!queue.isEmpty()) {
            if (++count > 3) {
                break;
            }
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int number = queue.remove();

                for (String button: buttons) {
                    int nextNumber = calculate(number, button);

                    if (!set.contains(nextNumber)) {
                        set.add(nextNumber);
                        queue.add(nextNumber);
                        total += nextNumber;
                    }
                }
            }
        }

        return total;
    }

    private int calculate(int number, String button) {
        if (button.length() == 1) {
            //[A]
            number = number * 10 + Integer.parseInt(button);
        } else if (button.charAt(0) == '*') {
            //[*A]
            number = number * Character.getNumericValue(button.charAt(1));

        } else if (button.charAt(0) == '/') {
            //[/A]
            number = number / Character.getNumericValue(button.charAt(1));

        } else if (button.contains("->")) {
            //[A->B]
            number = Integer.parseInt(
                    String.valueOf(number).replace(
                            button.charAt(0),
                            button.charAt(button.length() - 1)
                    )
            );

        } else if (button.equals("oct")) {
            number = Integer.parseInt(
                    Integer.toOctalString(number)
            );
        } else if (button.equals("bksp")) {
            number /= 10;
        }

        return number;
    }

    private List<String> extractButtons(String input) {
        List<String> buttons = new ArrayList<>();

        int left = 0;

        while (left < input.length()) {
            if (input.charAt(left) != '[') {
                left++;
            } else {
                int right = left + 1;
                while (right < input.length() && input.charAt(right) != ']') {
                    right++;
                }

                buttons.add(input.substring(left + 1, right));
                left = right + 1;
            }
        }

        return buttons;
    }
}
