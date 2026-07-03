package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ApprvRouteListRespTest {

    private ApprvRouteListResp apprvRouteListResp;

    @BeforeEach
    public void setUp() {
        apprvRouteListResp = new ApprvRouteListResp();
    }

    @Test
    public void testDefaultConstructor() {
        assertNotNull(apprvRouteListResp);
    }

    @Test
    public void testParameterizedConstructor() {

        ApprvRouteListResp resp =
                new ApprvRouteListResp("101,102", "John Doe", "New");

        assertEquals("101,102", resp.getRouteDetailIds());
        assertEquals("John Doe", resp.getApprover());
    }

    @Test
    public void testGettersAndSetters() {

        ApprvRouteListResp resp =
                new ApprvRouteListResp("101,102", "John Doe", "New");

        resp.setRouteDetailIds("201,202");
        resp.setApprover("Jane Smith");
        resp.setApproverId("A101");

        assertEquals("201,202", resp.getRouteDetailIds());
        assertEquals("Jane Smith", resp.getApprover());
        assertEquals("A101", resp.getApproverId());
    }

    @Test
    void testToString() {

        ApprvRouteListResp resp =
                new ApprvRouteListResp("101,102", "John Doe", "New");

        resp.setApproverId("A101");

        String expected =
                "ApprvRouteListResp [routeDetailIds=101,102, approver=John Doe, approverId=A101]";

        assertEquals(expected, resp.toString());
    }
}