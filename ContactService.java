package Contact;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactID(), contact);
    }

    public void deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contactID);
    }

    public Contact getContact(String contactID) {
        return contacts.get(contactID);
    }

    public void updateFirstName(String contactID, String firstName) {
        contacts.get(contactID).setFirstName(firstName);
    }

    public void updateLastName(String contactID, String lastName) {
        contacts.get(contactID).setLastName(lastName);
    }

    public void updateNumber(String contactID, String number) {
        contacts.get(contactID).setNumber(number);
    }

    public void updateAddress(String contactID, String address) {
        contacts.get(contactID).setAddress(address);
    }
}