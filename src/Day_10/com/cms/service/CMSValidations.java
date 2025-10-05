package Day_10.com.cms.service;

import java.time.LocalDate;
import Day_10.com.cms.core.Customer;
import Day_10.com.cms.core.ServicePlan;
import Day_10.com.cms.custom_exceptions.CMSHandlingException;

public class CMSValidations {
    // Method to validate all inputs
    public static Customer validateAllInputs(String firstName, String lastName, String email, 
                                           String password, int regAmount, String dob, 
                                           String plan, Customer[] customers) 
                                           throws CMSHandlingException {
        // Check for duplicate email
        checkForDuplicate(email, customers);
        
        // Parse the date and service plan
        LocalDate dateOfBirth = LocalDate.parse(dob);
        ServicePlan servicePlan = ServicePlan.valueOf(plan.toUpperCase());
        
        // Return a new Customer object with validated inputs
        return new Customer(firstName, lastName, email, password, 
                          regAmount, dateOfBirth, servicePlan);
    }

    // Method to check for duplicate email
    public static void checkForDuplicate(String email, Customer[] custs) 
                                       throws CMSHandlingException {
        // Create a temporary customer object with just the email for comparison
        Customer newCust = new Customer(email);
        
        // Check against existing customers
        for (Customer c : custs) {
            if (c != null && c.equals(newCust)) {
                throw new CMSHandlingException("Email already exists! Please use a different email.");
            }
        }
    }
}
