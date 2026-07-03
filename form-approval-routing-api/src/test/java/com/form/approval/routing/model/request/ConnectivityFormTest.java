package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ConnectivityFormTest {

    @Test
    void testNoArgsConstructorAndSettersGetters() {

        ConnectivityForm form = new ConnectivityForm();

        assertNotNull(form);

        form.setConnectivityFormDetailID(1L);
        form.setAccount("ACC001");
        form.setDescription("Test Description");
        form.setAcBalance(1000.50);
        form.setFromAmount(100.00);
        form.setToAmount(500.00);
        form.setIndicator("Y");

        assertEquals(1L, form.getConnectivityFormDetailID());
        assertEquals("ACC001", form.getAccount());
        assertEquals("Test Description", form.getDescription());
        assertEquals(1000.50, form.getAcBalance());
        assertEquals(100.00, form.getFromAmount());
        assertEquals(500.00, form.getToAmount());
        assertEquals("Y", form.getIndicator());
    }

    @Test
    void testAllArgsConstructor() {

        ConnectivityForm form = new ConnectivityForm(
                2L,
                "ACC002",
                "Sample Desc",
                2000.00,
                300.00,
                700.00,
                "N"
        );

        assertEquals(2L, form.getConnectivityFormDetailID());
        assertEquals("ACC002", form.getAccount());
        assertEquals("Sample Desc", form.getDescription());
        assertEquals(2000.00, form.getAcBalance());
        assertEquals(300.00, form.getFromAmount());
        assertEquals(700.00, form.getToAmount());
        assertEquals("N", form.getIndicator());
    }

    @Test
    void testToString() {

        ConnectivityForm form = new ConnectivityForm(
                3L,
                "ACC003",
                "Desc",
                1500.00,
                200.00,
                800.00,
                "Y"
        );

        String result = form.toString();

        assertNotNull(result);
        assertTrue(result.contains("ACC003"));
        assertTrue(result.contains("Desc"));
        assertTrue(result.contains("indicator=Y"));
    }
}