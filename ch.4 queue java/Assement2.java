import java.util.Queue;
import java.util.LinkedList;

public class Assement2 {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();


        queue.offer("Farhan");
        queue.offer("Sahra");
        queue.offer("Baashir");


        System.out.println("Dequeued: " + queue.poll());


        System.out.println("First: " + queue.peek());


        queue.offer("Deeqo");
        queue.offer("Ayaan");


        System.out.println("Size: " + queue.size());


        System.out.println("Is Empty: " + queue.isEmpty());


    }
}