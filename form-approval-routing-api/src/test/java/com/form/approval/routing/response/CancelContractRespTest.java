package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CancelContractRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		CancelContractResp resp = new CancelContractResp();

		resp.setSuccess(true);
		resp.setMessage("Contract cancelled successfully");
		resp.setAccessedOn("2026-02-23");
		resp.setId(1001L);

		assertTrue(resp.isSuccess());
		assertEquals("Contract cancelled successfully", resp.getMessage());
		assertEquals("2026-02-23", resp.getAccessedOn());
		assertEquals(1001L, resp.getId());
	}

	@Test
	public void testParameterizedConstructor() {
		CancelContractResp resp = new CancelContractResp(true, "Cancelled", "2026-02-23", 2002L);

		assertTrue(resp.isSuccess());
		assertEquals("Cancelled", resp.getMessage());
		assertEquals("2026-02-23", resp.getAccessedOn());
		assertEquals(2002L, resp.getId());
	}

	@Test
	void testToString() {
		CancelContractResp resp = new CancelContractResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}

}
