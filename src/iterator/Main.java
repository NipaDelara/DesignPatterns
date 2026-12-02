package iterator;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Sequence sequence = new FibonacciSequence();
        Iterator<Integer> iterator = sequence.iterator();

        // Ask the user for the number of elements
        System.out.print("Enter number of elements: ");
        int count = scanner.nextInt();

        // Validate input
        if (count <= 0) {
            System.out.println("Enter a positive number.");
        } else {
            System.out.println("Fibonacci sequence:");

            // Generate Fibonacci numbers
            for (int i = 0; i < count && iterator.hasNext(); i++) {
                System.out.print(iterator.next() + " ");
            }

            System.out.println();
        }

        scanner.close();
    }
}