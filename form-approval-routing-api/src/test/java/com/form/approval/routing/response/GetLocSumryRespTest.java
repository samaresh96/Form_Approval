package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetLocSumryRespTest {

	@Test
	public void testNoArgsConstructor() {
		GetLocSumryResp resp = new GetLocSumryResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetLocSumryResp resp = new GetLocSumryResp(101L, "123 Main St", "Dallas", "TX", "75001");

		assertEquals(101L, resp.getLocationId());
		assertEquals("123 Main St", resp.getAddress());
		assertEquals("Dallas", resp.getCity());
		assertEquals("TX", resp.getState());
		assertEquals("75001", resp.getZip());
	}

	@Test
	public void testGettersAndSetters() {
		GetLocSumryResp resp = new GetLocSumryResp();

		resp.setLocationId(202L);
		resp.setAddress("456 Elm St");
		resp.setCity("Austin");
		resp.setState("TX");
		resp.setZip("73301");

		assertEquals(202L, resp.getLocationId());
		assertEquals("456 Elm St", resp.getAddress());
		assertEquals("Austin", resp.getCity());
		assertEquals("TX", resp.getState());
		assertEquals("73301", resp.getZip());
	}

	@Test
	void testToString() {
		GetLocSumryResp resp = new GetLocSumryResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
