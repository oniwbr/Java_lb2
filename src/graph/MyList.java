package graph;

public class MyList<E> {

    private Object[] elements;
    private int size;
    private int capacity;

    public MyList() {
        this.capacity = 10;
        this.size = 0;
        this.elements = new Object[capacity];
    }

    public void add(E element) {
        if (size == capacity) {
            resize();
        }
        elements[size++] = element;
    }

    public E get(int index) {
        return (E) elements[index];
    }

    public int size() {
        return size;
    }

    private void resize() {
        capacity *= 2;
        Object[] newArr = new Object[capacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = elements[i];
        }
        elements = newArr;
    }
}
