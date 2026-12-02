package iterator;
import java.util.Iterator;

public class FibonacciSequence implements Sequence {

    // Generate the next Fibonacci number
    public long generateNext(long previous, long current) {
        return previous + current;
    }

    // Create a new independent iterator
    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(this);
    }
}