package Day_15.com.cms.service;

import Day_15.com.cms.core.Customer;
import Day_15.com.cms.custom_exceptions.CMSHandlingException;

public interface CMSService {
    String registerCustomer(String firstName, String lastName, String email, String password, int regAmount, String dob,
            String plan) throws CMSHandlingException;

    void displayCustomerDetails();

    Customer signIn(String email, String password) throws CMSHandlingException;

    String changePassword(String email, String oldPassword, String newPass) throws CMSHandlingException;

    String unsubscribeCustomer(String email) throws CMSHandlingException;

    void searchByPlanAndDate(String plan, String date);

    void sortCustomersByEmail();
}
