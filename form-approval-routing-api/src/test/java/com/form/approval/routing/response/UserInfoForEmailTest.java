package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserInfoForEmailTest {

    @Test
    void testDefaultConstructor() {
        UserInfoForEmail user = new UserInfoForEmail();

        assertEquals(0L, user.getId());
        assertNull(user.getUserId());
        assertNull(user.getUserName());
        assertNull(user.getEmail());
    }

    @Test
    void testParameterizedConstructor() {
        UserInfoForEmail user = new UserInfoForEmail(1L, "U123", "John Doe", "john.doe@test.com");

        assertEquals(1L, user.getId());
        assertEquals("U123", user.getUserId());
        assertEquals("John Doe", user.getUserName());
        assertEquals("john.doe@test.com", user.getEmail());
    }

    @Test
    void testGettersAndSetters() {
        UserInfoForEmail user = new UserInfoForEmail();

        user.setId(2L);
        user.setUserId("U456");
        user.setUserName("Jane Smith");
        user.setEmail("jane.smith@test.com");

        assertEquals(2L, user.getId());
        assertEquals("U456", user.getUserId());
        assertEquals("Jane Smith", user.getUserName());
        assertEquals("jane.smith@test.com", user.getEmail());
    }

    @Test
    void testToString() {
        UserInfoForEmail user = new UserInfoForEmail(3L, "U789", "Alice", "alice@test.com");
        String str = user.toString();

        assertNotNull(str);
        assertTrue(str.contains("UserInfoForEmail"));
        assertTrue(str.contains("U789"));
        assertTrue(str.contains("Alice"));
        assertTrue(str.contains("alice@test.com"));
    }
}