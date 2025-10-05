package Day_10.com.cms.core;

import java.time.LocalDate;

public class Customer {
    // HAS-A association
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private int regAmount;
    private LocalDate dob;
    private ServicePlan plan;
    // for auto increment
    private static int idCounter;

    public Customer(String firstName, String lastName, String email, String password, int regAmount, LocalDate dob,
            ServicePlan plan) {
        this.id = ++idCounter;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.regAmount = regAmount;
        this.dob = dob;
        this.plan = plan;
    }
    
    // Overloaded constructor to wrap only email
    public Customer(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + 
               ", email=" + email + ", regAmount=" + regAmount + ", dob=" + dob + ", plan=" + plan + "]";
    }
    
    @Override
    public boolean equals(Object o) {
        System.out.println("in customer equals ");
        if (o instanceof Customer) {
            Customer c = (Customer) o;
            return this.email.equals(c.email);
        }
        return false;
    }

    public String getEmail() {
        return email;
    }
}
