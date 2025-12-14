package Package2;

// Singly linked list to store multiple tasks per key
//class TaskList {
//    ListNode head;
//
//    public void add(Task task) {
//        ListNode newNode = new ListNode(task);
//        newNode.next = head;
//        head = newNode; // Insert at head for simplicity
//    }
//
//    public boolean remove(Task task) {
//        ListNode current = head, prev = null;
//
//        while (current != null) {
//            if (Objects.equals(current.task.description, task.description)) {
//                if (prev == null) head = current.next; // Remove head node
//                else prev.next = current.next;
//                return true;
//            }
//            prev = current;
//            current = current.next;
//        }
//        return false;
//    }
//
//    public void printTasks() {
//        ListNode current = head;
//        while (current != null) {
//            System.out.print(current.task + " -> ");
//            current = current.next;
//        }
//        System.out.println("null");
//    }
//}


class TaskList {
    public ListNode head;

    public TaskList() {
        this.head = null;
    }

    public void add(Task data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
        } else {
            ListNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public boolean remove(Task data) {
        if (head == null) return false;

        if (head.task == data) {
            head = head.next;
            return true;
        }

        ListNode temp = head;
        while (temp.next != null && temp.next.task != data) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
            return true;
        }
        return false;
    }

    public void display() {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.task.id + " , "  + temp.task.status + " , " + temp.task.title + " , " + temp.task.level + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public boolean search(Task data) {
        ListNode temp = head;
        while (temp != null) {
            if (temp.task == data) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void updateById(String id,String title, String status) {
        ListNode temp = head;

        while (temp != null) {
            if (temp.task.id.equals(id)) {
                temp.task.title = title;
                temp.task.status = status;
                return;  // Exit once the data is updated
            }
            temp = temp.next;
        }
        System.out.println("Node with id " + id + " not found.");
    }


}
