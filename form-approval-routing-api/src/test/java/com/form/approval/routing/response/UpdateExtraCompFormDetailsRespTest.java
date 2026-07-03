package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateExtraCompFormDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateExtraCompFormDetailsResp resp = new UpdateExtraCompFormDetailsResp();

		// Use setters
		resp.setSuccess(true);
		resp.setMessage("Update completed");
		resp.setUpdateId(Arrays.asList(101L, 102L, 103L));

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Update completed", resp.getMessage());
		assertEquals(3, resp.getUpdateId().size());
		assertEquals(Long.valueOf(101L), resp.getUpdateId().get(0));
		assertEquals(Long.valueOf(102L), resp.getUpdateId().get(1));
		assertEquals(Long.valueOf(103L), resp.getUpdateId().get(2));
	}

	@Test
	public void testAllArgsConstructor() {
		List<Long> ids = Arrays.asList(201L, 202L);
		UpdateExtraCompFormDetailsResp resp = new UpdateExtraCompFormDetailsResp(false, "Update failed", ids);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Update failed", resp.getMessage());
		assertEquals(2, resp.getUpdateId().size());
		assertEquals(Long.valueOf(201L), resp.getUpdateId().get(0));
		assertEquals(Long.valueOf(202L), resp.getUpdateId().get(1));
	}

	@Test
	void testToString() {
		UpdateExtraCompFormDetailsResp resp = new UpdateExtraCompFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
