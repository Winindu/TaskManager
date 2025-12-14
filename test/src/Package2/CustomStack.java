package Package2;
public class CustomStack {
    // The top of the stack
    private StackNode top;
    // Constructor to initialize the stack
    public CustomStack() {
        this.top = null;
    }

    // Push: add an element to the top of the stack
    public void push(Node data) {
        StackNode newNode = new StackNode(data);
        newNode.next = top;
        top = newNode;
    }

    // Pop: remove and return the element at the top of the stack
    public Node pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        Node poppedValue = top.data;
        top = top.next;
        return poppedValue;
    }

    // Peek: return the element at the top of the stack without removing it
    public Node peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return top.data;
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
    // Main method to demonstrate stack operations
}
