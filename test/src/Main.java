import Package2.TaskManager;

public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        String task1 = taskManager.add("Complete project report", "pending", "high");
        String task2 = taskManager.add("Schedule team meeting", "in-progress", "medium");
        String task3 = taskManager.add("Review code changes", "pending", "low");
//        taskManager.retrieve();

        String task4 = taskManager.add("Prepare presentation", "in-progress", "high");
        String task5 = taskManager.add("Respond to emails", "pending", "medium");
        String task6 = taskManager.add("Update documentation", "completed", "low");
        String task7 = taskManager.add("Plan sprint backlog", "pending", "high");
        String task8 = taskManager.add("Fix UI bugs", "in-progress", "medium");
        String task9 = taskManager.add("Write unit tests", "pending", "low");
        String task10 = taskManager.add("Optimize database queries", "pending", "high");
        String task11 = taskManager.add("Refactor legacy code", "in-progress", "medium");
        String task12 = taskManager.add("Conduct security audit", "pending", "low");
        String task13 = taskManager.add("Organize team building event", "completed", "high");
        String task14 = taskManager.add("Deploy latest release", "in-progress", "medium");
        String task15 = taskManager.add("Document API endpoints", "pending", "low");
        String task16 = taskManager.add("Analyze customer feedback", "pending", "high");
        String task17 = taskManager.add("Improve onboarding process", "in-progress", "medium");
        String task18 = taskManager.add("Upgrade server infrastructure", "pending", "low");
        String task19 = taskManager.add("Update user guide", "completed", "high");
        String task20 = taskManager.add("A1", "pending", "medium");

//         Printing task addition results
        System.out.println(task1);
        System.out.println(task2);
        System.out.println(task3);
        System.out.println(task4);
        System.out.println(task5);
        System.out.println(task6);
        System.out.println(task7);
        System.out.println(task8);
        System.out.println(task9);
        System.out.println(task10);
        System.out.println(task11);
        System.out.println(task12);
        System.out.println(task13);
        System.out.println(task14);
        System.out.println(task15);
        System.out.println(task16);
        System.out.println(task17);
        System.out.println(task18);
        System.out.println(task19);
        System.out.println(task20);

//        // Retrieving tasks to verify
        taskManager.retrieve();
        taskManager.retrieve("A1");
//
        // Updating five tasks
        String update1 = taskManager.update("A1", "Complete final project report", "in-progress");

        // Removing three tasks
        System.out.println("Removing tasks..");
        taskManager.remove();
        taskManager.remove();
        taskManager.remove();
//
//        // Removing tasks by input and status
        taskManager.remove("A7", "completed");
//
//        // Undoing three task removals
        System.out.println("Undoing tasks..");
        taskManager.undo();
        taskManager.undo();
        taskManager.undo();
        taskManager.undo();
    }
}