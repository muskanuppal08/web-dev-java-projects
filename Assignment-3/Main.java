// TASK 1: MyList Interface
interface MyList<T> {

    void add(T element);

    void insert(T element, int index);

    T get(int index);

    void delete(int index);

    int size();

    boolean isEmpty();
}

// TASK 2: Array-Based List Implementation
class MyArrayList<T> implements MyList<T> {

    private Object[] data;
    private int size;
    private int capacity;

    public MyArrayList() {
        capacity = 1;
        data = new Object[capacity];
        size = 0;
    }

    private void grow() {
        capacity = capacity * 2;
        Object[] newData = new Object[capacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    @Override
    public void add(T element) {
        if (size == capacity) {
            grow();
        }
        data[size++] = element;
    }

    @Override
    public void insert(T element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        if (size == capacity) {
            grow();
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = element;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        return (T) data[index];
    }

    @Override
    public void delete(int index) {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot delete from empty list");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}

// TASK 3: Linked-List-Based Implementation
class MyLinkedList<T> implements MyList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private int size;

    public MyLinkedList() {
        head = null;
        size = 0;
    }

    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    @Override
    public void insert(T element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        Node<T> newNode = new Node<>(element);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
        }
        size++;
    }

    @Override
    public T get(int index) {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        Node<T> temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.data;
    }

    @Override
    public void delete(int index) {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot delete from empty list");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        if (index == 0) {
            head = head.next;
        } else {
            Node<T> temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }
        size--;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}

// TASK 6: Driver Class Using Wildcards
public class Main {

    // Wildcard-based method
    public static void testList(MyList<?> list) {
        try {
            System.out.println("Size: " + list.size());
            System.out.println("Is Empty: " + list.isEmpty());

            // Force exception
            System.out.println("Accessing invalid index...");
            list.get(100);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Exception Caught: " + e.getMessage());

        } catch (IllegalStateException e) {
            System.out.println("Exception Caught: " + e.getMessage());

        } finally {
            System.out.println("Test Completed\n");
        }
    }

    public static void main(String[] args) {

        // Testing MyArrayList
        MyList<Integer> arrayList = new MyArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.insert(15, 1);

        System.out.println("ArrayList get(1): " + arrayList.get(1));
        testList(arrayList);

        // Testing MyLinkedList
        MyList<String> linkedList = new MyLinkedList<>();
        linkedList.add("Java");
        linkedList.add("Python");
        linkedList.insert("C++", 1);

        System.out.println("LinkedList get(1): " + linkedList.get(1));
        testList(linkedList);

        // Exception test: delete from empty list
        MyList<Double> emptyList = new MyLinkedList<>();
        try {
            emptyList.delete(0);
        } catch (IllegalStateException e) {
            System.out.println("Handled Empty List Exception: " + e.getMessage());
        }
    }
}
