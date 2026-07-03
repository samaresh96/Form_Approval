package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DriverListTest {

	@Test
	public void testDefaultConstructor() {
		DriverList driver = new DriverList();
		assertNotNull(driver);
	}

	@Test
	public void testParameterizedConstructor() {
		DriverList driver = new DriverList();

		assertEquals(1L, driver.getTrdId());
		assertEquals(100L, driver.getDriverId());
		assertEquals("John Doe", driver.getDriverName());
	}

	@Test
	public void testGettersAndSetters() {
		DriverList driver = new DriverList();

		driver.setTrdId(2L);
		driver.setDriverId(200L);
		driver.setDriverName("Jane Smith");
		driver.setDriverAssigned("Jane Smith");

		assertEquals(2L, driver.getTrdId());
		assertEquals(200L, driver.getDriverId());
		assertEquals("Jane Smith", driver.getDriverName());
		assertEquals("Jane Smith", driver.getDriverAssigned());
	}

	@Test
	void testToString() {
		DriverList resp = new DriverList();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}
}
