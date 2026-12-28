import java.util.Queue;
import java.util.LinkedList;

public class Assement {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        queue.add(3);
        queue.add(9);
        queue.add(12);
        System.out.println("Front: " + queue.peek());


        System.out.println("Removed: " + queue.remove());


        queue.offer(20);


        System.out.println("Polled: " + queue.poll());
        System.out.println("Size: " + queue.size());
        System.out.println("Queue: " + queue);
    }
}