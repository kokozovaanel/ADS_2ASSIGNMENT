import java.util.LinkedList;
import java.util.Queue;

public class MyQueue {
    private final Queue<Object> queue = new LinkedList<>();

    public void enqueue(Object value) {
        queue.add(value);
    }

    public Object dequeue() {
        if (queue.isEmpty()) return null;
        return queue.poll();
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    public void display() {
        if (queue.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (Object o : queue) {
                System.out.print(o + " ");
            }
            System.out.println();
        }
    }
}
