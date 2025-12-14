package Package2;


public class Task {
    String id;
    String title;
    String status;
    String level;
    Node current;

    Task(String id, String title, String status, String level) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.current = null;
        this.level = level;
    }
}