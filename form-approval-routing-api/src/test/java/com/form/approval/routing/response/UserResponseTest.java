package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserResponseTest {

	private UserResponse resp;

	@Before
	public void setUp() {
		resp = new UserResponse();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		UserResponse response = new UserResponse(1L, "user123", "John Doe", "Display Name", "Admin",
				"Description here");

		assertEquals(1L, response.getId());
		assertEquals("user123", response.getUserId());
		assertEquals("John Doe", response.getUserName());
		assertEquals("Display Name", response.getDisplayValue());
		assertEquals("Admin", response.getUsertype());
		assertEquals("Description here", response.getDescription());
	}

	@Test
	public void testGettersAndSetters() {
		UserResponse resp = new UserResponse();
		resp.setId(2L);
		resp.setUserId("user456");
		resp.setUserName("Jane Smith");
		resp.setDisplayValue("Jane Display");
		resp.setUsertype("User");
		resp.setDescription("Another description");

		assertEquals(2L, resp.getId());
		assertEquals("user456", resp.getUserId());
		assertEquals("Jane Smith", resp.getUserName());
		assertEquals("Jane Display", resp.getDisplayValue());
		assertEquals("User", resp.getUsertype());
		assertEquals("Another description", resp.getDescription());
	}

	@Test
	void testToString() {
		UserResponse resp = new UserResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
