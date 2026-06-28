package Contact; 

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    void testAddContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "100",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        assertNotNull(service.getContact("100"));
    }

    @Test
    void testDeleteContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "101",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        service.deleteContact("101");

        assertNull(service.getContact("101"));
    }

    @Test
    void testUpdateFirstName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "102",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        service.updateFirstName("102", "John");

        assertEquals("John",
                service.getContact("102").getFirstName());
    }

    @Test
    void testUpdateLastName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "103",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        service.updateLastName("103", "Smith");

        assertEquals("Smith",
                service.getContact("103").getLastName());
    }

    @Test
    void testUpdatePhone() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "104",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        service.updateNumber("104", "1112223333");

        assertEquals("1112223333",
                service.getContact("104").getNumber());
    }

    @Test
    void testUpdateAddress() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "105",
                "Randy",
                "Marsh",
                "5555555555",
                "123 Main Street");

        service.addContact(contact);

        service.updateAddress("105", "555 Nowhere Ave");

        assertEquals("555 Nowhere Ave",
                service.getContact("105").getAddress());
    }

    @Test
    void testDuplicateContactID() {

        ContactService service = new ContactService();

        Contact contact1 = new Contact(
                "200",
                "John",
                "Smith",
                "1234567890",
                "Address 1");

        Contact contact2 = new Contact(
                "200",
                "Jane",
                "Smith",
                "0987654321",
                "Address 2");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }
}