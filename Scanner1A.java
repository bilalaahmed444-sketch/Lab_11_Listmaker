Limport java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        while (!done) {
            displayList(list);
            Object SafeInput = null;
            String choice = SafeInput.toString(in,
                    "Enter [A]dd, [D]elete, [I]nsert, [P]rint, [Q]uit",
                    "[AaDdIiPpQq]").toUpperCase();

            switch (choice) {
                case "A":
                    addItem(list);
                    break;

                case "D":
                    deleteItem(list);
                    break;

                case "I":
                    insertItem(list);
                    break;

                case "P":
                    printList(list);
                    break;

                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }

        System.out.println("Goodbye!");
    }

    //--------------------------------------------------------------
    // Menu Option Methods
    //--------------------------------------------------------------

    private static void addItem(ArrayList<String> list) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
        System.out.println("Item added.");
    }

    private static void deleteItem(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        printList(list);

        int choice = SafeInput.getRangedInt(
                in,
                "Enter number of item to delete",
                1,
                list.size()
        );

        list.remove(choice - 1);
        System.out.println("Item deleted.");
    }

    private static void insertItem(ArrayList<String> list) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");

        int position = SafeInput.getRangedInt(
                in,
                "Enter list position (1–" + (list.size() + 1) + ")",
                1,
                list.size() + 1
        );

        list.add(position - 1, item);
        System.out.println("Item inserted.");
    }

    private static void printList(ArrayList<String> list) {
        System.out.println("\n----- Current List -----");
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("------------------------\n");
    }

    //--------------------------------------------------------------
    // Display Menu + List
    //--------------------------------------------------------------
    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");
        if (list.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, list.get(i));
            }
        }

        System.out.println("\nMenu Options:");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit");
    }
}
