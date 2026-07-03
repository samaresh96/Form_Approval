package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class TravelFormDetailsTest {

	private TravelFormDetails travelForm;

	@Before
	public void setUp() {
		travelForm = new TravelFormDetails();
	}

	@Test
	public void testSettersAndGetters() {
		TravelFormDetails travelForm = new TravelFormDetails();
		travelForm.setId(1L);
		travelForm.setFormNo(1001L);
		travelForm.setAccount("ACC123");
		travelForm.setEmpName("John Doe");
		travelForm.setEmpId("EMP01");
		travelForm.setTravelYo("2026");
		travelForm.setTravelFromDate("2026-01-20");
		travelForm.setTravelToDate("2026-01-25");
		travelForm.setNoOfDays(5);
		travelForm.setFood(150.50);
		travelForm.setMilage(200.75);
		travelForm.setHotel(500.00);
		travelForm.setAmount(851.25);
		travelForm.setTitle("Business Trip");

		assertEquals(1L, travelForm.getId());
		assertEquals(1001L, travelForm.getFormNo());
		assertEquals("ACC123", travelForm.getAccount());
		assertEquals("John Doe", travelForm.getEmpName());
		assertEquals("EMP01", travelForm.getEmpId());
		assertEquals("2026", travelForm.getTravelYo());
		assertEquals("2026-01-20", travelForm.getTravelFromDate());
		assertEquals("2026-01-25", travelForm.getTravelToDate());
		assertEquals(5, travelForm.getNoOfDays());
		assertEquals(150.50, travelForm.getFood(), 0.01);
		assertEquals(200.75, travelForm.getMilage(), 0.01);
		assertEquals(500.00, travelForm.getHotel(), 0.01);
		assertEquals(851.25, travelForm.getAmount(), 0.01);
		assertEquals("Business Trip", travelForm.getTitle());
	}

	@Test
	public void testAllArgsConstructor() {
		TravelFormDetails travelForm = new TravelFormDetails(1L, 1001L, "ACC123", "John Doe", "EMP01", "2026",
				"2026-01-20", "2026-01-25", 5, 150.50, 200.75, 500.00, 851.25, "title");

		assertEquals(1L, travelForm.getId());
		assertEquals(1001L, travelForm.getFormNo());
		assertEquals("John Doe", travelForm.getEmpName());
		assertEquals("EMP01", travelForm.getEmpId());
		assertEquals(851.25, travelForm.getAmount(), 0.01);
		assertEquals("Conference", travelForm.getTitle());
	}

	@Test
	void testToString() {
		TravelFormDetails travelForm = new TravelFormDetails();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, travelForm.toString());
	}

}
