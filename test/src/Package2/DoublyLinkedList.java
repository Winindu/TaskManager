package Package2;
public class DoublyLinkedList {

    public Node head, tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(Task task) {
        Node newNode = new Node(task);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(Task task) {
        Node newNode = new Node(task);
        task.current = newNode;

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    public boolean restore(Node node) {
        if (node == null) return false;

        // If list is empty, make this node the head and tail
        if (head == null) {
            head = tail = node;
            size++;
            return true;
        }

        // If node.prev is null, it should be inserted at the beginning
        if (node.prev == null) {
            node.next = head;
            head.prev = node;
            head = node;
        }
        // If node.next is null, it should be inserted at the end
        else if (node.next == null) {
            node.prev.next = node;
            node.prev = tail;
            tail = node;
        }
        // If inserting in between
        else {
            node.prev.next = node;
            node.next.prev = node;
        }

        size++;
        return true;
    }


    public Node remove() {
        if (head == null) return null;
        Node removedNode = head;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        size--;
        return removedNode;
    }

    public Node remove(Node node) {
        if (node == null || head == null) return null;

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }

        size--;
        return node;
    }

    public Task removeLast() {
        if (tail == null) return null;
        Task data = tail.data;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        size--;
        return data;
    }

    public void displayForward() {
        Node current = head;
        while (current != null) {
            System.out.print("[" + current.data.id + ", " + current.data.title + ", " + current.data.status + "] <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void displayBackward() {
        Node current = tail;
        while (current != null) {
            System.out.print("[" + current.data.id + ", " + current.data.title + ", " + current.data.status + "] <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public int size() {
        return size;
    }
}

