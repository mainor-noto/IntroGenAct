// PART A: Generic class
// ============================
public class Box<T> {
    private T value;

    public Box() {
        this.value = null;
    }


    public Box(T value) {
        // TODO: store value
        this.value = value;
    }

    public void set(T value) {
        // TODO: store value
        this.value = value;
    }

    public void set(Box<T> box){
        this.value = box.value;
    }

    public T get() {
        // TODO: return value
        return value;
    }

    public boolean isEmpty() {
        // TODO: return true if value == null
        return value == null;
    }
}