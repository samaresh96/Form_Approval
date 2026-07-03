package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdatePaymentFormDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdatePaymentFormDetailsResp resp = new UpdatePaymentFormDetailsResp();

		// Use setters
		resp.setSuccess(true);
		resp.setMessage("Payment update completed");
		resp.setUpdateId(Arrays.asList(1001L, 1002L, 1003L));

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Payment update completed", resp.getMessage());
		assertEquals(3, resp.getUpdateId().size());
		assertEquals(Long.valueOf(1001L), resp.getUpdateId().get(0));
		assertEquals(Long.valueOf(1002L), resp.getUpdateId().get(1));
		assertEquals(Long.valueOf(1003L), resp.getUpdateId().get(2));
	}

	@Test
	public void testAllArgsConstructor() {
		List<Long> ids = Arrays.asList(2001L, 2002L);
		UpdatePaymentFormDetailsResp resp = new UpdatePaymentFormDetailsResp(false, "Payment update failed", ids);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Payment update failed", resp.getMessage());
		assertEquals(2, resp.getUpdateId().size());
		assertEquals(Long.valueOf(2001L), resp.getUpdateId().get(0));
		assertEquals(Long.valueOf(2002L), resp.getUpdateId().get(1));
	}

	@Test
	void testToString() {
		UpdatePaymentFormDetailsResp resp = new UpdatePaymentFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
