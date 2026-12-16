
public class MyArrayList<E> {

    public static final int INITIAL_CAPACITY = 16;

    private E[] data;
    private int size;

    public MyArrayList() {
        this(INITIAL_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public MyArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Initial capacity cannot be negative.");
        }
        this.data = (E[]) new Object[initialCapacity];
        this.size = 0;
    }
    
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size >= data.length) {
            int newCapacity = size * 2 + 1;
            E[] newData = (E[]) new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }

    public void add(E element) {
        ensureCapacity();
        data[size] = element;
        size++;
    }

    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        ensureCapacity();

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = element;
        size++;
    }

    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index:" + index);
        }
        return data[index];
    }

    public E set(int index, E element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index:" + index);
        }
        E oldElement = data[index];
        data[index] = element;
        return oldElement;
    }

    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index:" + index);
        }
        E removed = data[index];

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        data[size] = null;
        return removed;
    }

    public E removeLast() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty, cannot remove last element.");
        }

        E removed = data[size - 1];
        size--;
        data[size] = null;
        return removed;
    }

    public int indexOf(Object obj) {
        for (int i = 0; i < size; i++) {
            if (obj == null) {
                if (data[i] == null) {
                    return i;
                }
            } else {
                if (obj.equals(data[i])) {
                    return i;
                }
            }
        }
        return -1;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public boolean remove(Object obj) {
        int idx = indexOf(obj);
        if (idx == -1) {
            return false;
        }
        remove(idx);
        return true;
    }

    public void swap(int i, int j) {
        if (i < 0 || i >= size || j < 0 || j >= size) {
            throw new IndexOutOfBoundsException("Invalid indices: " + i + ", " + j);
        }

        if (i == j) {
            return;
        }

        E temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }
}
