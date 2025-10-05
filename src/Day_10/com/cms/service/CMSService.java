package Day_10.com.cms.service;

import Day_10.com.cms.custom_exceptions.CMSHandlingException;

// Business Logic Layer (Service Layer) Interface
public interface CMSService {
    // Register customer
    String registerCustomer(String firstName, String lastName, String email, 
                          String password, int regAmount, String dob,
                          String plan) throws CMSHandlingException;
    
    // Display all customer details
    void displayCustomerDetails();
}
