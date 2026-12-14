import java.io.IOException;
import java.nio.file.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day8 {
    private static final Pattern PATTERN = Pattern.compile(
            "Seed:\\s*(?<seed>\\S+)\\R" +
            "Password start:\\s*(?<start>\\d+)\\R" +
            "Password length:\\s*(?<length>\\d+)"
    );

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("./inputs/day_8"));
        Matcher matcher = PATTERN.matcher(input);

        String seed = null;
        int passwordStart = 0;
        int passwordLength = 0;

        if (matcher.find()) {
            seed = matcher.group("seed");
            passwordStart = Integer.parseInt(matcher.group("start"));
            passwordLength = Integer.parseInt(matcher.group("length"));
        }

        System.out.println("Day8");
        System.out.println("Part 1 answer: " + new Day8().solvePartOne(seed, passwordStart, passwordLength));
        System.out.println("Part 2 answer: " + new Day8().solvePartTwo(seed, passwordStart, passwordLength));
    }

    private String solvePartOne(String seed, int passwordStart, int passwordLength) {
        return findPassword(seed, passwordStart, passwordLength);
    }

    private String solvePartTwo(String seed, int passwordStart, int passwordLength) {
        return findPassword(seed, 100000000000000L + passwordStart, passwordLength);
    }

    private String findPassword(String seed, long passStartPosition, int passLength) {
        StringBuilder builder = new StringBuilder(seed);

        long cnt = seed.length();
        int maxNeededLength = 1;

        while (cnt < passStartPosition + passLength) {
            cnt += maxNeededLength;
            maxNeededLength++;
        }

        maxNeededLength *= 2;

        int length = 1;
        int offset = 0;
        long currentTotalLength = seed.length();

        while (currentTotalLength <= passStartPosition + passLength) {
            if (currentTotalLength < maxNeededLength) {
                String nextPart = new StringBuilder(builder.substring(offset, offset + length)).reverse().toString();
                builder.append(nextPart);
            }

            if (currentTotalLength + length >= passStartPosition + passLength) {
                String nextPart = new StringBuilder(builder.substring(offset, offset + length)).reverse().toString();
                int diff = (int) (passStartPosition - currentTotalLength) - 1;
                return nextPart.substring(diff, diff + passLength);
            }

            currentTotalLength += length;
            offset++;
            length++;
        }

        return null;
    }
}
