package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FormVsUserRespTest {

    @Test
    void testDefaultConstructor() {
        FormVsUserResp resp = new FormVsUserResp();

        assertNull(resp.getId());
        assertNull(resp.getUserId());
        assertNull(resp.getEmployeeId());
        assertNull(resp.getName());
        assertNull(resp.getEmail());
        assertEquals(0, resp.getLocationId());
        assertNull(resp.getUserType());
        assertFalse(resp.isActive());
        assertNull(resp.getFormType());
    }

    @Test
    void testParameterizedConstructor() {
        FormVsUserResp resp = new FormVsUserResp(
                1L, "user123", 1001L, "John Doe", "john.doe@example.com",
                10, "ADMIN", true, "LEAVE"
        );

        assertEquals(1L, resp.getId());
        assertEquals("user123", resp.getUserId());
        assertEquals(1001L, resp.getEmployeeId());
        assertEquals("John Doe", resp.getName());
        assertEquals("john.doe@example.com", resp.getEmail());
        assertEquals(10, resp.getLocationId());
        assertEquals("ADMIN", resp.getUserType());
        assertTrue(resp.isActive());
        assertEquals("LEAVE", resp.getFormType());
    }

    @Test
    void testGettersAndSetters() {
        FormVsUserResp resp = new FormVsUserResp();
        resp.setId(2L);
        resp.setUserId("user456");
        resp.setEmployeeId(1002L);
        resp.setName("Jane Smith");
        resp.setEmail("jane.smith@example.com");
        resp.setLocationId(20);
        resp.setUserType("USER");
        resp.setActive(false);
        resp.setFormType("EXPENSE");

        assertEquals(2L, resp.getId());
        assertEquals("user456", resp.getUserId());
        assertEquals(1002L, resp.getEmployeeId());
        assertEquals("Jane Smith", resp.getName());
        assertEquals("jane.smith@example.com", resp.getEmail());
        assertEquals(20, resp.getLocationId());
        assertEquals("USER", resp.getUserType());
        assertFalse(resp.isActive());
        assertEquals("EXPENSE", resp.getFormType());
    }

    @Test
    void testToString() {
        FormVsUserResp resp = new FormVsUserResp(
                3L, "user789", 1003L, "Alice Brown", "alice.brown@example.com",
                30, "MANAGER", true, "TRAVEL"
        );

        String str = resp.toString();
        assertNotNull(str);
        assertTrue(str.contains("FormVsUserResp"));
        assertTrue(str.contains("Alice Brown"));
        assertTrue(str.contains("TRAVEL"));
    }
}