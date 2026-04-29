import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Stack;

public class TaskManager {
    private PriorityQueue<Task> tasks;
    private Stack<Action> history;
    private HashMap<Integer, Task> taskMap;

    public TaskManager() {
        tasks = new PriorityQueue<>();
        history = new Stack<>();
        taskMap = new HashMap<>();
    }

    public void addTask(int id, String title, String description, int priority) {
        if (taskMap.containsKey(id)) {
            System.out.println("Task ID already exists.");
            printTasksAfterOperation("Add Task Failed");
            return;
        }

        if (priority < 1) {
            System.out.println("Priority must be 1 or greater.");
            printTasksAfterOperation("Add Task Failed");
            return;
        }

        Task task = new Task(id, title, description, priority);
        tasks.add(task);
        taskMap.put(id, task);

        System.out.println("Task added successfully.");
        printTasksAfterOperation("After Insertion");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        ArrayList<Task> tempList = new ArrayList<>(tasks);
        Collections.sort(tempList);

        System.out.println("\n===== Tasks List =====");
        for (Task task : tempList) {
            System.out.println(task);
        }
    }

    public void executeHighestPriorityTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to execute.");
            printTasksAfterOperation("After Execute");
            return;
        }

        Task task = tasks.poll();
        task.setStatus("Completed");
        history.push(new Action("EXECUTE", task));
        taskMap.remove(task.getId());

        System.out.println("Executed highest priority task successfully:");
        System.out.println(task);

        printTasksAfterOperation("After Execute");
    }

    public void deleteTask(int id) {
        if (!taskMap.containsKey(id)) {
            System.out.println("Task not found.");
            printTasksAfterOperation("Delete Task Failed");
            return;
        }

        Task task = taskMap.get(id);
        tasks.remove(task);
        taskMap.remove(id);
        history.push(new Action("DELETE", task));

        System.out.println("Task deleted successfully.");
        printTasksAfterOperation("After Deletion");
    }

    public void undoLastOperation() {
        if (history.isEmpty()) {
            System.out.println("No operation to undo.");
            printTasksAfterOperation("After Undo");
            return;
        }

        Action lastAction = history.pop();
        Task task = lastAction.getTask();

        if (lastAction.getType().equals("DELETE")) {
            tasks.add(task);
            taskMap.put(task.getId(), task);
            System.out.println("Undo successful. Deleted task restored.");
        } else if (lastAction.getType().equals("EXECUTE")) {
            task.setStatus("Pending");
            tasks.add(task);
            taskMap.put(task.getId(), task);
            System.out.println("Undo successful. Executed task restored.");
        }

        printTasksAfterOperation("After Undo");
    }

    public void searchTask(int id) {
        System.out.println("\n===== Search Result =====");
        if (taskMap.containsKey(id)) {
            System.out.println("Task found:");
            System.out.println(taskMap.get(id));
        } else {
            System.out.println("Task not found.");
        }
    }

    public void displaySize() {
        System.out.println("\n===== Size Operation =====");
        System.out.println("Current number of tasks: " + tasks.size());
    }

    public void checkIfEmpty() {
        System.out.println("\n===== Empty Check =====");
        if (tasks.isEmpty()) {
            System.out.println("The task structure is empty.");
        } else {
            System.out.println("The task structure is not empty.");
        }
    }

    public void printTasksAfterOperation(String operationName) {
        System.out.println("\n===== " + operationName + " =====");
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        ArrayList<Task> tempList = new ArrayList<>(tasks);
        Collections.sort(tempList);

        for (Task task : tempList) {
            System.out.println(task);
        }
    }
}
