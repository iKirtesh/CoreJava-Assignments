package Day_15.com.cms.core;

import java.time.LocalDate;

public class Customer implements Comparable<Customer> {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private int regAmount;
    private LocalDate dob;
    private ServicePlan plan;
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

    public Customer(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
                + " password " + password + " , regAmount=" + regAmount + ", dob=" + dob + ", plan=" + plan + "]";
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

    @Override
    public int compareTo(Customer anotherCustomer) {
        System.out.println("in compareTo");
        return this.email.compareTo(anotherCustomer.email);
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPassword() {
        return password;
    }

    public int getRegAmount() {
        return regAmount;
    }

    public LocalDate getDob() {
        return dob;
    }

    public ServicePlan getPlan() {
        return plan;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
