package com.boutique.service;
 
import com.boutique.enums.Role;
import com.boutique.model.Session;
import com.boutique.model.User;
import com.boutique.util.DataStore;
import com.boutique.util.Result;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
import static org.junit.jupiter.api.Assertions.*;
 
class UsernameLengthTest {
 
    private AuthService authService;
 
    @BeforeEach
    void setUp() {
        DataStore.getInstance().reset();
        Session.clear();
        authService = new AuthService();
    }
 
    @AfterEach
    void tearDown() {
        Session.clear();
    }
 
    @Test
    void signUp_usernameTooLong_returnsFailure() {
        Result<User> result = authService.signUp(
                "a".repeat(31), "password123", "Test User", Role.STAFF);
        assertFalse(result.isSuccess());
    }
 
    @Test
    void signUp_usernameAtLimit_returnsSuccess() {
        Result<User> result = authService.signUp(
                "a".repeat(30), "password123", "Test User", Role.STAFF);
        assertTrue(result.isSuccess());
    }
}
