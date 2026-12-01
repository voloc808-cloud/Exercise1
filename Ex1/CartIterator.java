package Ex1;

/** ConcreteIterator (Iterator): bọc java.util.Iterator để che giấu cấu trúc lưu trữ. */
public class CartIterator implements Iterator {
    private final java.util.Iterator<Product> iterator;

    public CartIterator(java.util.Iterator<Product> iterator) {
        this.iterator = iterator;
    }

    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public Product next() {
        return iterator.next();
    }
}