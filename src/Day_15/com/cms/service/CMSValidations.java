package Day_15.com.cms.service;

import java.time.LocalDate;
import java.util.List;

import Day_15.com.cms.core.Customer;
import Day_15.com.cms.core.ServicePlan;
import Day_15.com.cms.custom_exceptions.CMSHandlingException;

public class CMSValidations {
    public static Customer validateAllInputs(String firstName, String lastName, String email, String password,
											 int regAmount, String dob, String plan, List<Customer> customers) throws CMSHandlingException {
        validateEmail(email);
        checkForDuplicate(email, customers);
        ServicePlan validPlan = parseAndValidatePlanAndAmount(plan, regAmount);
        return new Customer(firstName, lastName, email, password, regAmount, LocalDate.parse(dob), validPlan);
    }

    public static void checkForDuplicate(String email, List<Customer> list) throws CMSHandlingException {
        Customer newCust = new Customer(email);
        if (list.contains(newCust)) {
            throw new CMSHandlingException("Email already exists!");
        }
    }

    public static void validateEmail(String email) throws CMSHandlingException {
        String emailRegEx = "^[a-z][a-z0-9._-]*@[a-z]+\\.(com|org|net)$";
        if (!email.matches(emailRegEx))
            throw new CMSHandlingException("Invalid Email Format!");
    }

    public static ServicePlan parseAndValidatePlanAndAmount(String plan, int regAmount)
            throws IllegalArgumentException, CMSHandlingException {
        ServicePlan servicePlan = ServicePlan.valueOf(plan.toUpperCase());
        if (servicePlan.getPlanCost() != regAmount)
            throw new CMSHandlingException("Registration amount doesn't match the plan cost!");
        return servicePlan;
    }
}
