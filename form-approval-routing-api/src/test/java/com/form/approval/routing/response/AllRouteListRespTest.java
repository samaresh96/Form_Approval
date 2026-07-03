package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AllRouteListRespTest {

    @Test
    void testDefaultConstructor() {
        AllRouteListResp resp = new AllRouteListResp();

        assertNull(resp.getRouteId());
        assertNull(resp.getRouteName());
        assertNull(resp.getRouteType());
        assertNull(resp.getApproverCount());
        assertNull(resp.getSerialNumber());
        assertNull(resp.getInitiatorName());
        assertNull(resp.getRouteStatus());
    }

    @Test
    void testParameterizedConstructor() {
        AllRouteListResp resp = new AllRouteListResp(
                1L, 100L, "Route A", "Type X", 5L, "John Doe", true
        );

        assertEquals(1L, resp.getSerialNumber());
        assertEquals(100L, resp.getRouteId());
        assertEquals("Route A", resp.getRouteName());
        assertEquals("Type X", resp.getRouteType());
        assertEquals(5L, resp.getApproverCount());
        assertEquals("John Doe", resp.getInitiatorName());
        assertTrue(resp.getRouteStatus());
    }

    @Test
    void testGettersAndSetters() {
        AllRouteListResp resp = new AllRouteListResp();

        resp.setSerialNumber(2L);
        resp.setRouteId(200L);
        resp.setRouteName("Route B");
        resp.setRouteType("Type Y");
        resp.setApproverCount(10L);
        resp.setInitiatorName("Alice Smith");
        resp.setRouteStatus(false);

        assertEquals(2L, resp.getSerialNumber());
        assertEquals(200L, resp.getRouteId());
        assertEquals("Route B", resp.getRouteName());
        assertEquals("Type Y", resp.getRouteType());
        assertEquals(10L, resp.getApproverCount());
        assertEquals("Alice Smith", resp.getInitiatorName());
        assertFalse(resp.getRouteStatus());
    }

    @Test
    void testToString() {
        AllRouteListResp resp = new AllRouteListResp(
                3L, 300L, "Route C", "Type Z", 15L, "Bob Johnson", true
        );

        String str = resp.toString();
        assertNotNull(str);
        assertTrue(str.contains("AllRouteListResp"));
        assertTrue(str.contains("Route C"));
        assertTrue(str.contains("Bob Johnson"));
    }
}