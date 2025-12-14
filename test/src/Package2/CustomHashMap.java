package Package2;

// Custom HashMap Implementation
class CustomHashMap {
    private Entry[] table;
    private int size;
    private int capacity;
    private final double LOAD_FACTOR = 0.75;

    public CustomHashMap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        table = new Entry[capacity];
    }

    // Custom hash function
    private int hash(String input) {
        int hash = 7;
        int prime = 31;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            hash = (hash * prime) ^ (c * 17);
            hash = (hash << 3) | (hash >>> 29);
        }
        return Math.abs(hash) % capacity;
    }

    // Insert a task for a given key
    public void put(String key, Task task) {
        int index = hash(key);
        Entry current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                current.taskList.add(task);
                return;
            }
            current = current.next;
        }

        // No existing key, create new entry
        Entry newEntry = new Entry(key, task);
        newEntry.next = table[index]; // Separate chaining
        table[index] = newEntry;
        size++;

        if ((double) size / capacity > LOAD_FACTOR) {
            resize();
        }
    }

    // Retrieve tasks for a given key
    public TaskList get(String key) {
        int index = hash(key);
        Entry current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.taskList;
            }
            current = current.next;
        }
        return null;
    }
    public TaskList remove(String key) {
        int index = hash(key);
        Entry current = table[index],prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                TaskList taskList = current.taskList;
                if(prev==null) table[index] = current.next;
                else prev.next = current.next;
                size--;
                return taskList;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    // Remove a specific task for a given key
    public boolean remove(String key, Task task) {
        int index = hash(key);
        Entry current = table[index], prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                boolean removed = current.taskList.remove(task);
                if (removed && current.taskList.head == null) {
                    // Remove the entry if no more tasks
                    if (prev == null) table[index] = current.next;
                    else prev.next = current.next;
                }
                return removed;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    // Resize and rehash
    private void resize() {
        int newCapacity = capacity * 2;
        Entry[] newTable = new Entry[newCapacity];

        for (Entry entry : table) {
            while (entry != null) {
                int newIndex = Math.abs(hash(entry.key)) % newCapacity;
                Entry nextEntry = entry.next;
                entry.next = newTable[newIndex];
                newTable[newIndex] = entry;
                entry = nextEntry;
            }
        }

        table = newTable;
        capacity = newCapacity;
    }

    // Print entire HashMap
    public void printMap() {
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null) {
                Entry current = table[i];
                while (current != null) {
                    System.out.print("[" + current.key + "]: ");
                    current.taskList.display();
                    current = current.next;
                }
            }
        }
    }
}

