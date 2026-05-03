package StudentTaskMS;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            Menu.showMenu();
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    Menu.addTask();
                    break;
                case 2:
                    Menu.viewTask();
                    break;
                case 3:
                    Menu.searchTask();
                    break;
                case 4:
                    Menu.deleteTask();
                    break;
                case 5:
                    Menu.sortTask();
                    break;
                case 6:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (true);
    }
}