package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateQuoteDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		UpdateQuoteDetailsResp resp = new UpdateQuoteDetailsResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateQuoteDetailsResp resp = new UpdateQuoteDetailsResp(true, "Update successful", "2026-01-29", 9001L, 7001L);

		assertTrue(resp.isSuccess());
		assertEquals("Update successful", resp.getMessage());
		assertEquals("2026-01-29", resp.getAccessedOn());
		assertEquals(9001L, resp.getPaymentId());
		assertEquals(7001L, resp.getQuoteId());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateQuoteDetailsResp resp = new UpdateQuoteDetailsResp();

		resp.setSuccess(true);
		resp.setMessage("OK");
		resp.setAccessedOn("2026-02-01");
		resp.setPaymentId(8001L);
		resp.setQuoteId(6001L);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2026-02-01", resp.getAccessedOn());
		assertEquals(8001L, resp.getPaymentId());
		assertEquals(6001L, resp.getQuoteId());
	}

	@Test
	void testToString() {
		UpdateQuoteDetailsResp resp = new UpdateQuoteDetailsResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}

}
