package com.form.approval.routing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class FormRoutingApplicationTest {

    @Test
    void testMain() {
        assertDoesNotThrow(() -> 
            FormRoutingApplication.main(new String[]{})
        );
    }
}