package QueSkip;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {


    @Test
    void CustomerIdIncrements() {
        String customerName = "Adam";
        String customerSurname = "Turyk";
        String customerPhone = "07827184521";
        String customerEmail = "adamturyk@icloud.com";

        Customer customer1 = new Customer(customerName, customerSurname, customerPhone, customerEmail);
        Customer customer2 = new Customer(customerName, customerSurname, customerPhone, customerEmail);

        assertEquals(2, customer2.getCustomerId());



    }

}