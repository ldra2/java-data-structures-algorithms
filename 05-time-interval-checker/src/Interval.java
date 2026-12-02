/**
 * Author: Luis Reyes
 * Project: Programming Project 4
 * Date: April 5, 2026
 * Description: A generic immutable class that defines an interval for types 
 * implementing the Comparable interface.
 */

public class Interval<T extends Comparable<T>> {
    private final T start;
    private final T end;

    /**
     * Constructor that accepts the start and end of an interval.
     */
    public Interval(T start, T end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Determines if a given object is within the interval including endpoints.
     * @param value The object to check.
     * @return true if the object is inside the interval.
     */
    public boolean within(T value) {
        return value.compareTo(start) >= 0 && value.compareTo(end) <= 0;
    }

    /**
     * Checks if the passed interval is a subinterval (completely within) this one.
     * @param other The interval to compare.
     * @return true if the other interval is a subinterval.
     */
    public boolean subinterval(Interval<T> other) {
        return other.start.compareTo(this.start) >= 0 && other.end.compareTo(this.end) <= 0;
    }

    /**
     * Checks if the passed interval overlaps with this interval.
     * @param other The interval to compare.
     * @return true if the intervals overlap.
     */
    public boolean overlaps(Interval<T> other) {
        // Two intervals overlap if one doesn't end before the other starts
        return this.start.compareTo(other.end) <= 0 && other.start.compareTo(this.end) <= 0;
    }

    // Getters for start and end (No setters to maintain immutability )
    public T getStart() {
        return start;
    }

    public T getEnd() {
        return end;
    }
}
