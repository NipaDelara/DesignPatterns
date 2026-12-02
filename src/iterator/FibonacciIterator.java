package iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FibonacciIterator implements Iterator<Integer> {

    private final FibonacciSequence sequence;

    // State is stored inside the iterator so that
    // multiple iterators can work independently.
    private long previous = 1;
    private long current = 1;

    // Constructor
    public FibonacciIterator(FibonacciSequence sequence) {
        this.sequence = sequence;
    }

    // Check whether the next number fits in Integer
    @Override
    public boolean hasNext() {
        return previous <= Integer.MAX_VALUE;
    }

    // Return the next Fibonacci number
    @Override
    public Integer next() {

        // Prevent iteration beyond the Integer limit
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        // Save the number that will be returned
        int result = (int) previous;

        // Calculate the next Fibonacci number
        long nextNumber =
                sequence.generateNext(previous, current);

        // Update the state
        previous = current;
        current = nextNumber;

        return result;
    }
}
