package Day_10.com.cms.service;

import Day_10.com.cms.core.Customer;
import Day_10.com.cms.custom_exceptions.CMSHandlingException;
import static Day_10.com.cms.service.CMSValidations.*;

public class CMSServiceImpl implements CMSService {
    private Customer[] customers;
    private int counter;

    public CMSServiceImpl(int size) {
        this.customers = new Customer[size];
    }

    @Override
    public String registerCustomer(String firstName, String lastName, 
                                 String email, String password, int regAmount,
                                 String dob, String plan) throws CMSHandlingException {
        // Invoke validation method to validate all inputs
        Customer c = validateAllInputs(firstName, lastName, email, password, 
                                     regAmount, dob, plan, customers);
        customers[counter++] = c;
        return "Registration successful!";
    }
    
    @Override
    public void displayCustomerDetails() {
        for (Customer c : customers) {
            if (c != null) {
                System.out.println(c);
            }
        }
    }
}
