package iterator;

import java.util.Iterator;
import java.util.List;

public class FibonacciSequence implements Sequence{

    @Override
    public Iterator<Integer> iterator() {
        return new Fibonacci_Iterator();
    }

    public static void generateNext(List<Integer> sequence) {
        int current = sequence.getLast();
        int prev = sequence.size() > 1 ? sequence.get(sequence.size() - 2) : 0;
        int temp = current + prev;
        sequence.add(temp);
    }
}
