import java.util.ArrayList;
import java.util.List;

public class ContactManager {

    private List<Contact> contacts = new ArrayList<>();

    // CREATE
    public boolean addContact(Contact contact) {
        if (phoneExists(contact.getPhone())) {
            return false;
        }
        contacts.add(contact);
        return true;
    }

    // READ
    public void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    // SEARCH (Case-insensitive)
    public List<Contact> searchContact(String keyword) {
        List<Contact> results = new ArrayList<>();

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(c);
            }
        }

        return results;
    }

    // UPDATE
    public boolean updateContact(int index, String name, String phone, String email) {

        if (index < 0 || index >= contacts.size()) {
            return false;
        }

        // Prevent duplicate phone (if changed)
        if (!contacts.get(index).getPhone().equals(phone) && phoneExists(phone)) {
            return false;
        }

        Contact contact = contacts.get(index);
        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);

        return true;
    }

    // DELETE
    public boolean deleteContact(int index) {
        if (index < 0 || index >= contacts.size()) {
            return false;
        }

        contacts.remove(index);
        return true;
    }

    private boolean phoneExists(String phone) {
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                return true;
            }
        }
        return false;
    }

    public int getSize() {
        return contacts.size();
    }
}
