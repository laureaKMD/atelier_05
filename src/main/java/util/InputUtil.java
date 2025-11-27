package util;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static String nextLine(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    public static double nextDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Réessayez.");
            }
        }
    }

    public static int nextInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Réessayez.");
            }
        }
    }

    public static List<String> nextList(String prompt) {
        System.out.print(prompt + " (séparer par des virgules) : ");
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) return List.of();
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
