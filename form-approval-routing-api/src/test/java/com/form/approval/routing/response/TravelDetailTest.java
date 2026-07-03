package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TravelDetailTest {

	private TravelDetail travelDetail;

	@Before
	public void setUp() {
		travelDetail = new TravelDetail();
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		TravelDetail detail = new TravelDetail();

		detail.setId(1L);
		detail.setFormNo(1001L);
		detail.setAccount("ACC001");
		detail.setEmpName("John Doe");
		detail.setEmpId("EMP123");
		detail.setTravelTo("New York");
		detail.setTravelFromDate("2026-01-01");
		detail.setTravelToDate("2026-01-05");
		detail.setNoOfDays(4);
		detail.setFood("Yes");
		detail.setMilage("50km");
		detail.setHotel("Hilton");
		detail.setAmount("500");
		detail.setTitle("Business Trip");
		detail.setIndicator("ACTIVE");

		assertEquals(1L, detail.getId());
		assertEquals(1001L, detail.getFormNo());
		assertEquals("ACC001", detail.getAccount());
		assertEquals("John Doe", detail.getEmpName());
		assertEquals("EMP123", detail.getEmpId());
		assertEquals("New York", detail.getTravelTo());
		assertEquals("2026-01-01", detail.getTravelFromDate());
		assertEquals("2026-01-05", detail.getTravelToDate());
		assertEquals(4, detail.getNoOfDays());
		assertEquals("Yes", detail.getFood());
		assertEquals("50km", detail.getMilage());
		assertEquals("Hilton", detail.getHotel());
		assertEquals("500", detail.getAmount());
		assertEquals("Business Trip", detail.getTitle());
		assertEquals("ACTIVE", detail.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		TravelDetail detail = new TravelDetail(2L, 2002L, "ACC002", "Jane Smith", "EMP456", "London", "2026-02-01",
				"2026-02-03", 2, "No", "30km", "Marriott", "300", "Conference");

		assertEquals(2L, detail.getId());
		assertEquals(2002L, detail.getFormNo());
		assertEquals("ACC002", detail.getAccount());
		assertEquals("Jane Smith", detail.getEmpName());
		assertEquals("EMP456", detail.getEmpId());
		assertEquals("London", detail.getTravelTo());
		assertEquals("2026-02-01", detail.getTravelFromDate());
		assertEquals("2026-02-03", detail.getTravelToDate());
		assertEquals(2, detail.getNoOfDays());
		assertEquals("No", detail.getFood());
		assertEquals("30km", detail.getMilage());
		assertEquals("Marriott", detail.getHotel());
		assertEquals("300", detail.getAmount());
		assertEquals("Conference", detail.getTitle());
	}

	@Test
	void testToString() {
		TravelDetail travelDetail = new TravelDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, travelDetail.toString());
	}

}
