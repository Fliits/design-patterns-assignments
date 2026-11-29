package iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class Fibonacci_Iterator implements Iterator<Integer> {
    // Sequence is stored in the iterator to separate functionalities between the sequence class and the iterator.
    // The sequence class generates the next Fibonacci number, while the iterator class iterates the numbers.
    // While the iterator class now relies on the sequence class to generate the next Fibonacci number,
    // the sequence class is the one that handles creating the iterator in the first place.
    // A master-slave relationship allows for the iterator to be used even if the functionality of the sequence class
    // changes in the future, as long as the function of the iterator class remains the same.
    // The iterator class is also responsible for keeping track of the current index in the sequence,
    // which is not necessary for the sequence class to know about.
    // This saves memory and further separates functionality.
    // In a situation where multiple iterators are used, each one would have its own sequence and index,
    // allowing for multiple independent iterations over the same sequence.
    // This would also prevent sharing of the sequence between iterators, which could lead to unexpected behavior.
    // This is an acceptable trade-off, as storing the sequence in the sequence class would make handling
    // even one iterator, which is the most common use case, more difficult and less efficient.

    private final List<Integer> sequence;
    private int index = 0;

    public Fibonacci_Iterator(){
        sequence = new ArrayList<>();
        sequence.add(0); // First Fibonacci number
        sequence.add(1); // Second Fibonacci number
    }

    public boolean hasNext() {
        // Check if there are more generated integers in the Fibonacci sequence
        return index < sequence.size();
    }

    @Override
    public Integer next() {
        // Move to the next integer in the Fibonacci sequence and return it
        if (!hasNext()) {
            // If there are no more integers, generate the next one and return it
            FibonacciSequence.generateNext(sequence);
        }
        return sequence.get(index++);
    }

    @Override
    public void remove() {
        Iterator.super.remove();
    }

    @Override
    public void forEachRemaining(Consumer<? super Integer> action) {
        Iterator.super.forEachRemaining(action);
    }
}
