package customTools;

public class CustomQueue<T> {
    private class Node {
        T data;
        Node next;
        Node(T data) { this.data = data; }
    }

    private Node front, rear;
    private int size = 0;

    public void enqueue(T item) {
        Node node = new Node(item);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) return null;
        T item = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return item;
    }

    public T peek() {
        return isEmpty() ? null : front.data;
    }

    public boolean isEmpty() { return front == null; }

    public int size() { return size; }
}
