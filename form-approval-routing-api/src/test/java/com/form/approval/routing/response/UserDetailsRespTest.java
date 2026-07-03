package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserDetailsRespTest {

	private UserDetailsResp userDetailsResp;

	@Before
	public void setUp() {
		userDetailsResp = new UserDetailsResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(userDetailsResp);
	}

	@Test
	public void testAllArgsConstructor() {
		UserDetailsResp user = new UserDetailsResp("John Doe", "C123", "2026-02-23", "10:30", "john@example.com",
				"1234567890", "Full Address", "Main Street", "12A", "California", "Los Angeles", "90001", "USA",
				"RequestType", "January", "2026", true, false, true, "JD");

		assertEquals("John Doe", user.getName());
		assertEquals("C123", user.getCode());
		assertEquals("2026-02-23", user.getDate());
		assertEquals("10:30", user.getTime());
		assertEquals("john@example.com", user.getEmailId());
		assertEquals("1234567890", user.getPhone());
		assertEquals("Full Address", user.getAddress());
		assertEquals("Main Street", user.getStreet());
		assertEquals("12A", user.getHouseNo());
		assertEquals("California", user.getState());
		assertEquals("Los Angeles", user.getCity());
		assertEquals("90001", user.getZip());
		assertEquals("USA", user.getCountry());
		assertEquals("RequestType", user.getRequest());
		assertEquals("January", user.getMonths());
		assertEquals("2026", user.getYear());
		assertTrue(user.isConvicted());
		assertFalse(user.isComPurpose());
		assertTrue(user.isLegalProce());
		assertEquals("JD", user.getInitials());
	}

	@Test
	public void testGettersAndSetters() {
		UserDetailsResp user = new UserDetailsResp();
		user.setName("Jane Doe");
		user.setCode("C999");
		user.setDate("2026-01-01");
		user.setTime("09:00");
		user.setEmailId("jane@example.com");
		user.setPhone("9876543210");
		user.setAddress("Another Address");
		user.setStreet("Second Street");
		user.setHouseNo("45B");
		user.setState("Texas");
		user.setCity("Houston");
		user.setZip("77001");
		user.setCountry("USA");
		user.setRequest("NewRequest");
		user.setMonths("February");
		user.setYear("2026");
		user.setConvicted(false);
		user.setComPurpose(true);
		user.setLegalProce(false);
		user.setInitials("JD");

		assertEquals("Jane Doe", user.getName());
		assertEquals("C999", user.getCode());
		assertEquals("2026-01-01", user.getDate());
		assertEquals("09:00", user.getTime());
		assertEquals("jane@example.com", user.getEmailId());
		assertEquals("9876543210", user.getPhone());
		assertEquals("Another Address", user.getAddress());
		assertEquals("Second Street", user.getStreet());
		assertEquals("45B", user.getHouseNo());
		assertEquals("Texas", user.getState());
		assertEquals("Houston", user.getCity());
		assertEquals("77001", user.getZip());
		assertEquals("USA", user.getCountry());
		assertEquals("NewRequest", user.getRequest());
		assertEquals("February", user.getMonths());
		assertEquals("2026", user.getYear());
		assertFalse(user.isConvicted());
		assertTrue(user.isComPurpose());
		assertFalse(user.isLegalProce());
		assertEquals("JD", user.getInitials());
	}

	@Test
	void testToString() {
		UserDetailsResp userDetailsResp = new UserDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, userDetailsResp.toString());
	}

}
