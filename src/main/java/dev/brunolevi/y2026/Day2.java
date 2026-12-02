package dev.brunolevi.y2026;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2 {
    private static final String colorMap = "roygbv";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Give me the program");

        String program = scanner.nextLine();

        program = program.trim();
        program = program.replaceAll("\\s+", "");

        long remaining = program.length();
        long position = 0;
        long total = 0;

        Map<Character, Long> occurrences = program
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        while(remaining > 0) {
            for(int d = 6; d >= 1; d--) {
                char candidate = colorMap.charAt((int) ((position + d) % 6));
                if(occurrences.getOrDefault(candidate, 0L) > 0) {
                    total += d;
                    position = (position + d) % 6;
                    occurrences.put(candidate, occurrences.get(candidate) - 1);
                    remaining--;
                    break;
                }
            }
        }

        System.out.println("Total Distance: " + total);

        scanner.close();
    }

    private static long calculateDistance(long position, char color) {
        long distance = (colorMap.indexOf(color) - position + 6) % 6;
        return distance == 0 ? 6 : distance;
    }
}
