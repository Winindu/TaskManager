package Package2;


public class Node {
    Task data;
    Node prev, next;

    Node(Task data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
