import java.util.Objects;

// ============================
// PART E: Pair + swapPair + buildList
// ============================
public class Pair<A, B> {
    // TODO: private A first;
    // TODO: private B second;
    private A first;
    private B second;



    public Pair(A first, B second) {
        // TODO: store fields
        this.first = Objects.requireNonNull(first, "first cannot be null");
        this.second = Objects.requireNonNull(second, "second cannot be null");
    }

    public A getFirst() {
        // TODO
        return first;
    }

    public B getSecond() {
        // TODO
        return second;
    }

    @Override
    public String toString() {
        // TODO: return "(first, second)
        return "(%s, %s)".formatted(first,second);
    }
}