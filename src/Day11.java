import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.LongBinaryOperator;
import java.util.function.LongPredicate;

public class Day11 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_11"));

        System.out.println("Day11");
        System.out.println("Part 1 answer: " + new Day11().solvePartOne(input, 2026L));
        System.out.println("Part 2 answer: " + new Day11().solvePartTwo(input, 2026L));

    }

    public Long solvePartOne(String input, long init) {
        for (Expression expression: parse(input)) {
            init = expression.compute(init);
        }

        return init;
    }

    public Long solvePartTwo(String input, long init) {
        return null;
    }

    private List<Expression> parse(String input) {
        List<Expression> expressions = new ArrayList<>();

        for (String assignment: input.trim().split("\\R")) {
            String expression = Arrays.stream(assignment.split("="))
                    .map(String::trim)
                    .filter(str -> !str.equals("acc"))
                    .findFirst()
                    .orElseThrow();

            String[] parts = expression.split("\\s");
            Operation operation = Operation.of(parts[1]);
            long variable = parts[0].equals("acc")
                    ? Long.parseLong(parts[2])
                    : Long.parseLong(parts[0]);

            LongPredicate condition = null;

            if (parts.length == 7) {
                long operand = Long.parseLong(parts[6]);
                if (parts[5].equals(">")) {
                    condition = (acc) -> acc > operand;
                } else {
                    condition = (acc) -> acc < operand;
                }
            }

            expressions.add(new Expression(operation, variable, condition, expression));

        }

        return expressions;
    }

    record Expression(Operation operation, long variable, LongPredicate condition, String raw) {
        long compute(long acc) {
            return condition == null || condition.test(acc) ? operation.apply(acc, variable) : acc;
        }
    }
    enum Operation {
        ADD(Long::sum),
        SUB((a, b) -> (b - a));
        private final LongBinaryOperator operator;

        Operation(LongBinaryOperator operator) {
            this.operator = operator;
        }

        static Operation of(String sign) {
            return switch (sign) {
                case "+" -> Operation.ADD;
                case "-" -> Operation.SUB;
                default -> throw new IllegalArgumentException("Unsupported operator: " + sign);
            };
        }
        long apply(long a, long b) {
            return operator.applyAsLong(a, b);
        }
    }
}
