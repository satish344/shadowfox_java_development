import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ContactManager manager = new ContactManager();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addContact();
                    case 2 -> manager.listContacts();
                    case 3 -> searchContact();
                    case 4 -> editContact();
                    case 5 -> deleteContact();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        System.out.println("Exiting Contact Management System.");
    }

    private static void printMenu() {
        System.out.println("\n==== Contact Management System ====");
        System.out.println("[1] Add Contact");
        System.out.println("[2] List Contacts");
        System.out.println("[3] Search Contact");
        System.out.println("[4] Edit Contact");
        System.out.println("[5] Delete Contact");
        System.out.println("[0] Exit");
        System.out.print("Enter choice: ");
    }

    private static void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone (digits only): ");
        String phone = scanner.nextLine();

        if (!isValidPhone(phone)) {
            System.out.println("Invalid phone number.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return;
        }

        Contact contact = new Contact(name, phone, email);

        if (manager.addContact(contact)) {
            System.out.println("Contact added successfully.");
        } else {
            System.out.println("Phone number already exists.");
        }
    }

    private static void searchContact() {
        System.out.print("Enter name to search: ");
        String keyword = scanner.nextLine();

        List<Contact> results = manager.searchContact(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching contacts found.");
        } else {
            for (Contact c : results) {
                System.out.println(c);
            }
        }
    }

    private static void editContact() {

        manager.listContacts();

        if (manager.getSize() == 0) return;

        try {
            System.out.print("Enter contact number to edit: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;

            System.out.print("Enter new name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new phone: ");
            String phone = scanner.nextLine();

            if (!isValidPhone(phone)) {
                System.out.println("Invalid phone number.");
                return;
            }

            System.out.print("Enter new email: ");
            String email = scanner.nextLine();

            if (!isValidEmail(email)) {
                System.out.println("Invalid email.");
                return;
            }

            if (manager.updateContact(index, name, phone, email)) {
                System.out.println("Contact updated.");
            } else {
                System.out.println("Update failed (duplicate phone or invalid index).");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void deleteContact() {

        manager.listContacts();

        if (manager.getSize() == 0) return;

        try {
            System.out.print("Enter contact number to delete: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;

            if (manager.deleteContact(index)) {
                System.out.println("Contact deleted.");
            } else {
                System.out.println("Invalid contact number.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private static boolean isValidPhone(String phone) {
        return phone.matches("\\d+");
    }
}
