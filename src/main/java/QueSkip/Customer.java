package QueSkip;

public class Customer {

    private int customerId;
    private static int nextcustomerId = 1;
    private String customerName;
    private String customerSurname;
    private String customerPhone;
    private String customerEmail;

    //Constructors
    public Customer (String customerName, String customerSurname, String customerPhone, String customerEmail) {
       this.customerId = nextcustomerId++;
        this.customerName = customerName;
        this.customerSurname= customerSurname;
        this.customerPhone = customerPhone;
        this.customerEmail= customerEmail;
    }

    //Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerFullName() {
        return customerName + " " + customerSurname;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    //Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerSurname(String customerSurname) {
        this.customerSurname = customerSurname;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }


    }


