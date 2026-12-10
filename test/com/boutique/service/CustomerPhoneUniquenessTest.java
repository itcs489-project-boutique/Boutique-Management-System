package com.boutique.service;

import com.boutique.model.Customer;
import com.boutique.util.DataStore;
import com.boutique.util.Result;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerPhoneUniquenessTest {

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        DataStore.getInstance().reset();
        customerService = new CustomerService();
    }

    @Test
    void addCustomer_duplicatePhone_returnsFailure() {
        customerService.addCustomer("Mariam Ali", "mariam@test.com", "36001122", "Manama");

        Result<Customer> result = customerService.addCustomer(
                "Noor Hasan", "noor@test.com", "36001122", "Riffa");

        assertFalse(result.isSuccess());
    }

    @Test
    void updateCustomer_phoneOwnedByAnotherCustomer_returnsFailure() {
        customerService.addCustomer("Mariam Ali", "mariam@test.com", "36001122", "Manama");
        Customer second = customerService.addCustomer(
                "Noor Hasan", "noor@test.com", "36003344", "Riffa").getValue();

        Result<Customer> result = customerService.updateCustomer(
                second.getCustomerId(), "Noor Hasan", "noor@test.com", "36001122", "Riffa");

        assertFalse(result.isSuccess());
    }

    @Test
    void updateCustomer_keepingOwnPhone_returnsSuccess() {
        Customer customer = customerService.addCustomer(
                "Mariam Ali", "mariam@test.com", "36001122", "Manama").getValue();

        Result<Customer> result = customerService.updateCustomer(
                customer.getCustomerId(), "Mariam A. Ali", "mariam@test.com", "36001122", "Manama");

        assertTrue(result.isSuccess());
    }
}
