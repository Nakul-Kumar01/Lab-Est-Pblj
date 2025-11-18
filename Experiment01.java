import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TreeSet<Integer> numbers = new TreeSet<>();

        while (true) {
            System.out.print("Enter a number (or 'q' to quit): ");
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("q")) {
                break;
            }

            try {
                int number = Integer.parseInt(input);
                numbers.add(number);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        System.out.println("Unique numbers entered in ascending order:");
        for (Integer number : numbers) {
            System.out.println(number);
        }
    }
}