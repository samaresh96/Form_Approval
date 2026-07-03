package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ActionFormReportRespTest {

	@Test
	public void testConstructorAndGetters() {
		ActionFormReportResp resp = new ActionFormReportResp("AF_TYPE_1", 1001L, 2001L, "john.doe", "2024-01-10T10:15",
				"Action form description", "SUBMITTED", null, 3001L);

		assertEquals("AF_TYPE_1", resp.getAfType());
		assertEquals(1001L, resp.getAfNo());
		assertEquals(2001L, resp.getRoutingNo());
		assertEquals("john.doe", resp.getSubmitUser());
		assertEquals("2024-01-10T10:15", resp.getSubmitDateTime());
		assertEquals("Action form description", resp.getAfDesc());
		assertEquals("SUBMITTED", resp.getAfStatus());
		assertEquals(3001L, resp.getAfAttch());
	}

	@Test
	public void testSettersAndGetters() {
		ActionFormReportResp resp = new ActionFormReportResp();

		resp.setAfType("AF_TYPE_2");
		resp.setAfNo(1002L);
		resp.setRoutingNo(2002L);
		resp.setSubmitUser("jane.smith");
		resp.setSubmitDateTime("2024-02-15T09:30");
		resp.setAfDesc("Updated action form");
		resp.setAfStatus("APPROVED");
		resp.setAfAttch(3002L);

		assertEquals("AF_TYPE_2", resp.getAfType());
		assertEquals(1002L, resp.getAfNo());
		assertEquals(2002L, resp.getRoutingNo());
		assertEquals("jane.smith", resp.getSubmitUser());
		assertEquals("2024-02-15T09:30", resp.getSubmitDateTime());
		assertEquals("Updated action form", resp.getAfDesc());
		assertEquals("APPROVED", resp.getAfStatus());
		assertEquals(3002L, resp.getAfAttch());
	}

	@Test
	void testToString() {
		ActionFormReportResp resp = new ActionFormReportResp();
		String expectedString = "ApprvRouteListResp [routeDetailIds= routeDetailIds , approver= approver]";
		assertEquals(expectedString, resp.toString());
	}

}
