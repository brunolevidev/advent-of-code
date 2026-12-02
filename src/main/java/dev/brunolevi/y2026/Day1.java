package dev.brunolevi.y2026;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {
    public static void main( String[] args) {
        List<Integer> ids = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Give me your common id's");

        while(scanner.hasNextLine()) {
            String line = scanner.nextLine();

            if(line.equalsIgnoreCase("exit")) {
                break;
            } else {
                ids.add(Integer.parseInt(line));
            }
        }

        System.out.println("You added: " + ids.size() + " common ids");

        Map<Integer, Long> occurrences = ids.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Integer> commonIds = new ArrayList<>();

        occurrences.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.naturalOrder()))
                .limit(3)
                        .forEach(x -> commonIds.add(x.getKey()));

        Integer result = commonIds.stream().reduce(1, (a,b) -> a * b);

        System.out.println("Result: " + result);

        scanner.close();
    }
}
