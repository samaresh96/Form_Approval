package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateDriverDetailRequestTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateDriverDetailRequest request = new UpdateDriverDetailRequest();

		request.setIndicator("UPDATE");
		request.setId(1L);
		request.setDriverId(101L);
		request.setDriverName("John Doe");
		request.setUserId(500L);
		request.setActive(true);

		assertEquals("UPDATE", request.getIndicator());
		assertEquals(1L, request.getId());
		assertEquals(101L, request.getDriverId());
		assertEquals("John Doe", request.getDriverName());
		assertEquals(500L, request.getUserId());
		assertTrue(request.isActive());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateDriverDetailRequest request = new UpdateDriverDetailRequest("CREATE", 2L, 202L, "Jane Smith", 501L,
				false);

		assertEquals("CREATE", request.getIndicator());
		assertEquals(2L, request.getId());
		assertEquals(202L, request.getDriverId());
		assertEquals("Jane Smith", request.getDriverName());
		assertEquals(501L, request.getUserId());
		assertFalse(request.isActive());
	}

	@Test
	void testToString() {
		UpdateDriverDetailRequest req = new UpdateDriverDetailRequest();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
