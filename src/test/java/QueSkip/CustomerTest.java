package QueSkip;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {


    @Test
    void customerIdIncrements() {
        String customerName = "Adam";
        String customerSurname = "Turyk";
        String customerPhone = "07827184521";
        String customerEmail = "adamturyk@icloud.com";

        Customer customer1 = new Customer(customerName, customerSurname, customerPhone, customerEmail);
        Customer customer2 = new Customer(customerName, customerSurname, customerPhone, customerEmail);

        assertEquals(customer1.getCustomerId() + 1, customer2.getCustomerId());
    }

    @Test
    void customerEmailCanBeUpdated() {
        String customerName = "Adam";
        String customerSurname = "Turyk";
        String customerPhone = "07827184521";
        String customerEmail = "adamturyk@icloud.com";

        Customer customer1 = new Customer(customerName, customerSurname, customerPhone, customerEmail);
        customer1.setCustomerEmail("new@email.com");

        assertEquals("new@email.com", customer1.getCustomerEmail());
    }

    @Test
    void customerCreationFailsWhenNameIsEmpty() {
        String customerName = "";
        String customerSurname = "Turyk";
        String customerPhone = "07827184521";
        String customerEmail = "adamturyk@icloud.com";

        assertThrows(IllegalArgumentException.class, () -> {
           new Customer(customerName, customerSurname, customerPhone, customerEmail);
        });
    }

    @Test
    void customerCreationFailsWhenSurnameIsEmpty() {
        String customerName = "Adam";
        String customerSurname = "";
        String customerPhone = "07827184521";
        String customerEmail = "adamturyk@icloud.com";

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(customerName, customerSurname, customerPhone, customerEmail);
        });
    }

    @Test
    void customerCreationFailsWhenPhoneIsEmpty() {
        String customerName = "Adam";
        String customerSurname = "Turyk";
        String customerPhone = "";
        String customerEmail = "adamturyk@icloud.com";

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(customerName, customerSurname, customerPhone, customerEmail);
        });
    }

    @Test
    void customerCreationFailsWhenEmailIsEmpty() {
        String customerName = "Adam";
        String customerSurname = "Turyk";
        String customerPhone = "07827184521";
        String customerEmail = "";

        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(customerName, customerSurname, customerPhone, customerEmail);
        });
    }


}