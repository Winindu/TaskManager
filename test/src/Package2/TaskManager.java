package Package2;
public class TaskManager {
    private DoublyLinkedList highList;
    private DoublyLinkedList mediumList;
    private DoublyLinkedList lowList;

    private CustomHashMap H_id;
    private CustomHashMap M_id;
    private CustomHashMap L_id;

    private CustomHashMap H_title;
    private CustomHashMap M_title;
    private CustomHashMap L_title;

    private CustomStack completeStack;

    // Counters for generating task ids
    private int a;  // for high
    private int b;  // for medium
    private int c;  // for low

    public TaskManager() {
        highList = new DoublyLinkedList();
        mediumList = new DoublyLinkedList();
        lowList = new DoublyLinkedList();

        H_id = new CustomHashMap(10);
        M_id = new CustomHashMap(10);
        L_id = new CustomHashMap(10);

        H_title = new CustomHashMap(10);
        M_title = new CustomHashMap(10);
        L_title = new CustomHashMap(10);

        completeStack = new CustomStack();

        a = 0;
        b = 0;
        c = 0;
    }


    public String add(String title, String status, String level) {
        // Validate that the title does not conflict with id format
        Pair result = CheckId.convert(title);
        if (result.first != null) {  //dd
            return "Change the title so that it does not conflict with the id format.";
        }

        // Validate that the level is correct (case-insensitive)
        if (!level.equalsIgnoreCase("high") &&
                !level.equalsIgnoreCase("medium") &&
                !level.equalsIgnoreCase("low")) {
            return "The input for priority is incorrect. Please enter a valid one.";
        }

        Task newTask;
        CustomHashMap idMap;
        CustomHashMap titleMap;
        DoublyLinkedList taskList;
        String newId = "";

        // Create new task based on the priority level.
        if (level.equalsIgnoreCase("high")) {
            a++;
            newId = "A" + a; // e.g., A22
            idMap = H_id;
            titleMap = H_title;
            taskList = highList;
        } else if (level.equalsIgnoreCase("medium")) {
            b++;
            newId = "B" + b; // e.g., B22
            idMap = M_id;
            titleMap = M_title;
            taskList = mediumList;
        } else { // level is low
            c++;
            newId= "C" + c; // e.g., C22
            idMap = L_id;
            titleMap = L_title;
            taskList = lowList;
        }

        newTask = new Task(newId, title, status, level);
        taskList.addLast(newTask);
        append(newTask, titleMap, idMap, newId, title);
        return "Task added successfully.";
    }

    private void append(Task task, CustomHashMap titleMap, CustomHashMap idMap, String id, String title) {
        idMap.put(id, task);
        titleMap.put(title, task);
    }

    // Additional methods (e.g., complete task, remove task, etc.) can be added here.
    public Triplet search(String userInput) {
        Pair result = CheckId.convert(userInput);
        String first = result.first;  // Extract the first property from result

        TaskList HTL = null, MTL = null, LTL = null;  // TaskList is a custom singly linked list

        if (first != null) {
            if (first.equals("A")) {
                HTL = H_id.get(userInput);
            } else if (first.equals("B")) {
                MTL = M_id.get(userInput);
            } else if (first.equals("C")) {
                LTL = L_id.get(userInput);
            }
        } else {
            HTL = H_title.get(userInput);
            MTL = M_title.get(userInput);
            LTL = L_title.get(userInput);
        }

        return new Triplet(HTL, MTL, LTL);  // Returning a Pair containing the three lists
    }

    public void retrieve(){
        highList.displayForward();
        mediumList.displayForward();
        lowList.displayForward();
    }

    public void retrieve(String userInput){
        boolean found = false;
        Triplet triplet = search(userInput);
        if (triplet.first != null) {
            triplet.first.display();
            found = true;
        }

        if (triplet.second != null) {
            triplet.second.display();
            found = true;
        }

        if (triplet.third != null) {
            triplet.third.display();
            found = true;
        }
        if (!found){
            System.out.println("No task found");
        }

    }

    public String update(String id, String title, String status) {
        if (id != null){
            Pair result = CheckId.convert(title);
            if (result.first != null) {
                return "Change the title so that it does not conflict with the id format.";
            }
            Triplet triplet = search(id);
            result = CheckId.convert(id);
            if (result.first != null) {
                if ( result.first.equals("A")) {
                    triplet.first.updateById(id,title,status);
                }
                else if (result.first.equals("B")) {
                    triplet.second.updateById(id,title,status);
                }
                else if (result.first.equals("C")) {
                    triplet.third.updateById(id,title,status);
                }
                if(status == "complete"){
                    remove(id,status);
                }
                return "successfully updated.";
            }
            return "insert is not found" ;
        }
        return "insert an id.";
    }

    public void remove(){
        if (highList.head != null) {
            Node removedNode = highList.remove();
            pullOutById(H_id,H_title,removedNode.data.id);
            completeStack.push(removedNode);
        }
        else if (mediumList.head != null) {
            Node removedNode = mediumList.remove();
            pullOutById(M_id,M_title,removedNode.data.id);
            completeStack.push(removedNode);
        }
        else if (lowList.head != null) {
            Node removedNode = lowList.remove();
            pullOutById(L_id,L_title,removedNode.data.id);
            completeStack.push(removedNode);
        }else{
            System.out.println("Empty");
        }

    }

    public Task pullOutById(CustomHashMap idMap, CustomHashMap titleMap, String key) {
        TaskList taskList = idMap.remove(key);
        ListNode temp = taskList.head;
        while (temp != null) {
            titleMap.remove(temp.task.title,temp.task);
            return temp.task;
        }
        return null;
    }

    public void pullOutByTitle(CustomHashMap idMap, CustomHashMap titleMap, String key,String status,DoublyLinkedList priorityList) {
        TaskList taskList = titleMap.remove(key);
        ListNode temp = taskList.head;
        while (temp != null) {
            temp.task.status = status;
            priorityList.remove(temp.task.current);
            completeStack.push(temp.task.current);
            idMap.remove(temp.task.id,temp.task);
            temp = temp.next;
        }
    }

    public void remove(String userInput,String status){
        if (userInput != null){
            Pair result = CheckId.convert(userInput);
            if (result.first != null) {
                if (result.first.equals("A")) {
                    Task task = pullOutById(H_id,H_title,userInput);
                    if (status != null) {
                        task.status = status;
                    }
                    highList.remove(task.current);
                    completeStack.push(task.current);
                }
                else if (result.first.equals("B")) {
                    Task task = pullOutById(M_id,M_title,userInput);
                    if (status != null) {
                        task.status = status;
                    }
                    mediumList.remove(task.current);
                    completeStack.push(task.current);
                }
                else if (result.first.equals("C")) {
                    Task task = pullOutById(L_id,L_title,userInput);
                    if (status != null) {
                        task.status = status;
                    }
                    lowList.remove(task.current);
                    completeStack.push(task.current);
                }
            } else {
                pullOutByTitle(H_id,H_title,userInput,status,highList);
                pullOutByTitle(M_id,M_title,userInput,status,mediumList);
                pullOutByTitle(L_id,L_title,userInput,status,lowList);
            }
        }
    }

    public void undo(){
        Node popped = completeStack.pop();
        Task task = popped.data;
        DoublyLinkedList taskList;
        CustomHashMap idMap;
        CustomHashMap titleMap;
        Pair result = CheckId.convert(task.id);
        if (result.first != null) {
            if (result.first.equals("A")) {
                titleMap = H_title;
                idMap = H_id;
                highList.restore(popped);
                append(task, titleMap, idMap, task.id, task.title);
            }
            if (result.first.equals("B")) {
                titleMap = M_title;
                idMap = M_id;
                mediumList.restore(popped);
                append(task, titleMap, idMap, task.id, task.title);
            }
            if (result.first.equals("C")) {
                titleMap = L_title;
                idMap = L_id;
                mediumList.restore(popped);
                append(task, titleMap, idMap, task.id, task.title);
            }
        }
    }


}