package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class S3UploadResponseTest {

	private S3UploadResponse response;

	@Before
	public void setUp() {
		response = new S3UploadResponse();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(response);
	}

	@Test
	public void testParameterizedConstructor() {
		S3UploadResponse resp = new S3UploadResponse(true, "Upload successful", "GUID123", "/uploads/location", 101,
				false);

		assertTrue(resp.isSuccess());
		assertEquals("Upload successful", resp.getMessage());
		assertEquals("GUID123", resp.getGuid());
		assertEquals("/uploads/location", resp.getUploadLocation());
		assertEquals(101, resp.getStudentRegistrationDocumetId());
		assertFalse(resp.isFileRestrictedMsg());
	}

	@Test
	public void testGettersAndSetters() {
		S3UploadResponse response = new S3UploadResponse();
		response.setSuccess(false);
		response.setMessage("Failed upload");
		response.setGuid("GUID456");
		response.setUploadLocation("/uploads/otherLocation");
		response.setStudentRegistrationDocumetId(202);
		response.setFileRestrictedMsg(true);

		assertFalse(response.isSuccess());
		assertEquals("Failed upload", response.getMessage());
		assertEquals("GUID456", response.getGuid());
		assertEquals("/uploads/otherLocation", response.getUploadLocation());
		assertEquals(202, response.getStudentRegistrationDocumetId());
		assertTrue(response.isFileRestrictedMsg());
	}

	@Test
	void testToString() {
		S3UploadResponse response = new S3UploadResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, response.toString());
	}

}
