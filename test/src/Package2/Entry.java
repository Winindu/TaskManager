package Package2;

class Entry {
    String key;
    TaskList taskList;
    Entry next; // For separate chaining

    public Entry(String key, Task task) {
        this.key = key;
        this.taskList = new TaskList();
        this.taskList.add(task);
        this.next = null;
    }
}
