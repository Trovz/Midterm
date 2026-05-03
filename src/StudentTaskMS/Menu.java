package StudentTaskMS;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void showMenu() {
        System.out.println("\n========== STUDENT TASK MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Search Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Sort Tasks");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void addTask() {
        Student student = new Student();

        System.out.print("\nEnter Task ID: ");
        int taskId = input.nextInt();
        input.nextLine();

        for (Student s : students) {
            if (s.getTaskID() == taskId) {
                System.out.println("Task ID already exists!");
                return;
            }
        }

        student.setTaskID(taskId);

        System.out.print("Enter Task Name: ");
        String taskName = input.nextLine();
        student.setTaskName(taskName);

        System.out.print("Enter Priority Level (High/Medium/Low): ");
        String priorLevel = input.nextLine();
        student.setPriorLevel(priorLevel);

        students.add(student);
        System.out.println("Task has been added!");
    }

    public static void viewTask() {
        if (students.isEmpty()) {
            System.out.println("\nNo tasks available.");
            return;
        }
        System.out.println("\n======== Task List ========");
        System.out.printf("%-5s | %-20s | %-10s%n", "ID", "Task Name", "Priority");
        System.out.println("------+----------------------+-----------");
        for (Student s : students) {
            System.out.printf("%-5d | %-20s | %-10s%n",
                    s.getTaskID(), s.getTaskName(), s.getPriorLevel());
        }
    }

    public static void searchTask() {
        System.out.print("\nEnter Task ID to search: ");
        int taskId = input.nextInt();
        input.nextLine();

        for (Student s : students) {
            if (s.getTaskID() == taskId) {
                System.out.println("\nTask found:");
                System.out.printf("%-5s | %-20s | %-10s%n", "ID", "Task Name", "Priority");
                System.out.println("------+----------------------+-----------");
                System.out.printf("%-5d | %-20s | %-10s%n",
                        s.getTaskID(), s.getTaskName(), s.getPriorLevel());
                return;
            }
        }
        System.out.println("No task with ID " + taskId + " found.");
    }

    public static void deleteTask() {
        System.out.print("\nEnter Task ID to delete: ");
        int taskId = input.nextInt();
        input.nextLine();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getTaskID() == taskId) {
                students.remove(i);
                System.out.println("Task has been deleted!");
                return;
            }
        }
        System.out.println("No task with ID " + taskId + " found.");
    }

    public static void sortTask() {
        if (students.isEmpty()) {
            System.out.println("\nNo tasks to sort.");
            return;
        }

        for (int i = 1; i < students.size(); i++) {
            Student key = students.get(i);
            int j = i - 1;

            while (j >= 0 && students.get(j).getTaskID() > key.getTaskID()) {
                students.set(j + 1, students.get(j));
                j--;
            }
            students.set(j + 1, key);
        }

        System.out.println("\nTasks sorted by Task ID (ascending).");
        viewTask();
    }
}