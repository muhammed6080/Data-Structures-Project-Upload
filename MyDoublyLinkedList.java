
public class MyDoublyLinkedList<E> {

    public static class DoublyNode<E> {

        public E element;
        public DoublyNode<E> next;
        public DoublyNode<E> prev;

        public DoublyNode(E element) {
            this.element = element;
            this.next = null;
            this.prev = null;
        }
    }

    private DoublyNode<E> head;
    private DoublyNode<E> tail;
    private int size;

    public MyDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public DoublyNode<E> getHead() {
        return head;
    }

    public DoublyNode<E> getTail() {
        return tail;
    }
    
    public void addFirstNode(DoublyNode<E> node) {
        if (node == null) {
            throw new IllegalArgumentException("Node is empty: " + node);
        }
        node.prev = null;
        node.next = head;

        if (head != null) {
            head.prev = node;
        } else {
            tail = node;
        }
        head = node;
        size++;
    }

    public DoublyNode<E> addFirst(E element) {
        DoublyNode<E> newNode = new DoublyNode<>(element);
        addFirstNode(newNode);
        return newNode;
    }

    public DoublyNode<E> addLast(E element) {
        DoublyNode<E> newNode = new DoublyNode<>(element);

        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return newNode;
    }

    public DoublyNode<E> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        DoublyNode<E> current;

        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    public E get(int index) {
        return getNode(index).element;
    }

    public DoublyNode<E> add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == 0) {
            return addFirst(element);
        }
        if (index == size) {
            return addLast(element);
        }

        DoublyNode<E> current = getNode(index);
        DoublyNode<E> prevNode = current.prev;
        DoublyNode<E> newNode = new DoublyNode<>(element);

        newNode.prev = prevNode;
        newNode.next = current;
        prevNode.next = newNode;
        current.prev = newNode;
        size++;
        return newNode;
    }

    public E removeNode(DoublyNode<E> node) {
        if (node == null) {
            throw new IllegalArgumentException("Node cannot be null");
        }

        E removed = node.element;

        if (node.prev != null) {
            node.prev.next = node.next;
        } 
        else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        node.prev = null;
        node.next = null;
        size--;
        return removed;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E removeFirst() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("The list is empty");
        }
        return removeNode(head);
    }

    public E removeLast() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("The list is empty");
        }
        return removeNode(tail);
    }

    public E remove(int index) {
        DoublyNode<E> target = getNode(index);
        return removeNode(target);
    }

    public void moveToFront(DoublyNode<E> node) {
        if (node == null) {
            throw new IllegalArgumentException("Node is empty: " + node);
        }

        if (node == head) {
            return;
        }

        removeNode(node);
        addFirstNode(node);
    }

    public void move(int fromIndex, int toIndex) {
        if (fromIndex < 0 || fromIndex >= size || toIndex < 0 || toIndex >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + fromIndex);
        }
        if (fromIndex == toIndex) {
            return;
        }
        DoublyNode<E> node = getNode(fromIndex);
        removeNode(node);
        if (toIndex == 0) {
            addFirstNode(node);
        } else if (toIndex == size) {
            tail.next = node;
            node.prev = tail;
            node.next = null;
            tail = node;
            size++;
        } else {
            DoublyNode<E> target = getNode(toIndex);
            DoublyNode<E> prevNode = target.prev;
            node.prev = prevNode;
            node.next = target;
            prevNode.next = node;
            target.prev = node;
            size++;
        }
    }

    public int size() {
        return size;
    }

    public void clear() {
        DoublyNode<E> current = head;

        while (current != null) {
            DoublyNode<E> nextNode = current.next;
            current.prev = null;
            current.next = null;
            current.element = null;
            current = nextNode;
        }
        head = null;
        tail = null;
        size = 0;
    }
}
