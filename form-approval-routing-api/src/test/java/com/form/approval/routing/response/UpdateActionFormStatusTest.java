package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class UpdateActionFormStatusTest {

    @Test
    void testDefaultConstructorAndSetters() {

        UpdateActionFormStatus status = new UpdateActionFormStatus();

        status.setTagId(100L);
        status.setResult("SUCCESS");

        assertEquals(100L, status.getTagId());
        assertEquals("SUCCESS", status.getResult());
    }

    @Test
    void testParameterizedConstructor() {

        UpdateActionFormStatus status =
                new UpdateActionFormStatus(200L, "FAILED");

        assertEquals(200L, status.getTagId());
        assertEquals("FAILED", status.getResult());
    }

    @Test
    void testDefaultValues() {

        UpdateActionFormStatus status = new UpdateActionFormStatus();

        assertEquals(0L, status.getTagId());
        assertNull(status.getResult());
    }

    @Test
    void testToString() {

        UpdateActionFormStatus status =
                new UpdateActionFormStatus(300L, "COMPLETED");

        String expected =
                "UpdateActionFormStatus [tagId=300, result=COMPLETED]";

        assertEquals(expected, status.toString());
    }
}