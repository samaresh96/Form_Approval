package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GenerateCodeRequestTest {

	private GenerateCodeRequest generateCodeRequest;

	@Before
	public void setUp() {
		generateCodeRequest = new GenerateCodeRequest();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(generateCodeRequest);
	}

	@Test
	public void testParameterizedConstructor() {
		GenerateCodeRequest req = new GenerateCodeRequest(1L, "John Doe", "john.doe@example.com", "REG123", "ACTIVE",
				"Y");

		assertEquals(1L, req.getId());
		assertEquals("John Doe", req.getName());
		assertEquals("john.doe@example.com", req.getEmail());
		assertEquals("REG123", req.getRegistrationCode());
		assertEquals("ACTIVE", req.getStatus());
		assertEquals("Y", req.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {

		GenerateCodeRequest generateCodeRequest = new GenerateCodeRequest(1L, "John Doe", "john.doe@example.com",
				"REG123", "ACTIVE", "Y");
		generateCodeRequest.setId(10L);
		generateCodeRequest.setName("Alice");
		generateCodeRequest.setEmail("alice@test.com");
		generateCodeRequest.setRegistrationCode("CODE999");
		generateCodeRequest.setStatus("INACTIVE");
		generateCodeRequest.setIndicator("N");

		assertEquals(10L, generateCodeRequest.getId());
		assertEquals("Alice", generateCodeRequest.getName());
		assertEquals("alice@test.com", generateCodeRequest.getEmail());
		assertEquals("CODE999", generateCodeRequest.getRegistrationCode());
		assertEquals("INACTIVE", generateCodeRequest.getStatus());
		assertEquals("N", generateCodeRequest.getIndicator());
	}

	@Test
	void testToString() {
		GenerateCodeRequest generateCodeRequest = new GenerateCodeRequest(1L, "John Doe", "john.doe@example.com",
				"REG123", "ACTIVE", "Y");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, generateCodeRequest.toString());
	}

}
