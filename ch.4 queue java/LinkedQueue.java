public class LinkedQueue<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public LinkedQueue() {
        front = null;
        rear = null;
        count = 0;
    }

    public void enqueue(T element) {
        Node newNode = new Node(element);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;
    }

    public T dequeue() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }

        T element = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;
        return element;
    }

    public T first() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }

        return front.data;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        Node current = front;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }
}

