package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateTravelDetailsReqTest {

	private UpdateTravelDetailsReq req;

	@Before
	public void setUp() {
		req = new UpdateTravelDetailsReq();
	}

	@Test
	public void testSettersAndGetters() {
		UpdateTravelDetailsReq req = new UpdateTravelDetailsReq();
		req.setTravelId(101L);
		req.setAccount("ACC001");
		req.setEmployeeName("John Doe");
		req.setEmployeeId("EMP123");
		req.setTravelTo("New York");
		req.setFromDate("2024-01-01");
		req.setToDate("2024-01-05");
		req.setNoOfDays(4L);
		req.setFood(100.50);
		req.setMilage(75.25);
		req.setHotel(500.00);
		req.setAmount(675.75);
		req.setIndicator("ACTIVE");

		assertEquals(101L, req.getTravelId());
		assertEquals("ACC001", req.getAccount());
		assertEquals("John Doe", req.getEmployeeName());
		assertEquals("EMP123", req.getEmployeeId());
		assertEquals("New York", req.getTravelTo());
		assertEquals("2024-01-01", req.getFromDate());
		assertEquals("2024-01-05", req.getToDate());
		assertEquals(4L, req.getNoOfDays());
		assertEquals(100.50, req.getFood(), 0.001);
		assertEquals(75.25, req.getMilage(), 0.001);
		assertEquals(500.00, req.getHotel(), 0.001);
		assertEquals(675.75, req.getAmount(), 0.001);
		assertEquals("ACTIVE", req.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateTravelDetailsReq req = new UpdateTravelDetailsReq(202L, "ACC002", "Jane Smith", "EMP456", "London",
				"2024-02-10", "2024-02-15", 5L, 150.00, 80.00, 600.00, 830.00, "NEW", "title");

		assertEquals(202L, req.getTravelId());
		assertEquals("ACC002", req.getAccount());
		assertEquals("Jane Smith", req.getEmployeeName());
		assertEquals("EMP456", req.getEmployeeId());
		assertEquals("London", req.getTravelTo());
		assertEquals("2024-02-10", req.getFromDate());
		assertEquals("2024-02-15", req.getToDate());
		assertEquals(5L, req.getNoOfDays());
		assertEquals(150.00, req.getFood(), 0.001);
		assertEquals(80.00, req.getMilage(), 0.001);
		assertEquals(600.00, req.getHotel(), 0.001);
		assertEquals(830.00, req.getAmount(), 0.001);
		assertEquals("NEW", req.getIndicator());
	}

	@Test
	void testToString() {
		UpdateTravelDetailsReq req = new UpdateTravelDetailsReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}
}
