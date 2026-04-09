import java.util.ArrayList;

public class MyStack {
    private ArrayList<String> stack = new ArrayList<>();

    public void push(String value) {
        stack.add(value);
    }

    public String pop() {
        if (stack.isEmpty()) return "Stack is empty";
        return stack.remove(stack.size() - 1);
    }

    public String peek() {
        if (stack.isEmpty()) return "Stack is empty";
        return stack.get(stack.size() - 1);
    }

    public boolean empty() {
        return stack.isEmpty();
    }
}
