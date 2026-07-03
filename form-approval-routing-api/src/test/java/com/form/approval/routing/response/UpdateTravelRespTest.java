package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateTravelRespTest {

	private UpdateTravelResp updateTravelResp;

	@Before
	public void setUp() {
		updateTravelResp = new UpdateTravelResp();
	}

	@Test
	public void testSettersAndGetters() {
		UpdateTravelResp updateTravelResp = new UpdateTravelResp();
		updateTravelResp.setSuccess(true);
		updateTravelResp.setMessage("Update successful");
		updateTravelResp.setAccessedOn("2026-01-21");
		updateTravelResp.setId(100L);

		assertEquals(true, updateTravelResp.isSuccess());
		assertEquals("Update successful", updateTravelResp.getMessage());
		assertEquals("2026-01-21", updateTravelResp.getAccessedOn());
		assertEquals(100L, updateTravelResp.getId());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateTravelResp resp = new UpdateTravelResp(true, "Done", "2026-01-21", 200L);

		assertEquals(true, resp.isSuccess());
		assertEquals("Done", resp.getMessage());
		assertEquals("2026-01-21", resp.getAccessedOn());
		assertEquals(200L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateTravelResp resp = new UpdateTravelResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}
}
