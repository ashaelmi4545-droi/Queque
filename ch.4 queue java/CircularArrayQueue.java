public class CircularArrayQueue<T> {

    private T[] queue;
    private int front;
    private int rear;
    private int count;

    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int capacity) {
        queue = (T[]) new Object[capacity];
        front = 0;
        rear = 0;
        count = 0;
    }

    public void enqueue(T element) {

        if (size() == queue.length)
            expandCapacity();

        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    public T dequeue() {

        if (count == 0) {
            throw new RuntimeException("Queue is empty");
        }

        T element = queue[front];
        queue[front] = null;

        front = (front + 1) % queue.length;
        count--;

        return element;
    }

    public int size() {
        return count;
    }

    @SuppressWarnings("unchecked")
    public void expandCapacity() {

        T[] largerQueue = (T[]) new Object[queue.length * 2];

        for (int i = 0; i < count; i++) {
            largerQueue[i] = queue[(front + i) % queue.length];
        }

        queue = largerQueue;
        front = 0;
        rear = count;
    }

    public void printQueue() {

        for (int i = 0; i < count; i++) {
            System.out.print(queue[(front + i) % queue.length] + " ");
        }

        System.out.println();
    }
}