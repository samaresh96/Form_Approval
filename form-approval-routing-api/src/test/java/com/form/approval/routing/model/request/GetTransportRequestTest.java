package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetTransportRequestTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetTransportRequest req = new GetTransportRequest();

		req.setFormNo(1001L);
		req.setPageSize(50);
		req.setPageNumber(1);
		req.setUserId(2001L);
		req.setCallFrom("APP");
		req.setConfigKeys("KEY1,KEY2");
		req.setDisplayValue("Display");
		req.setTransportReqId(3001L);
		req.setLookupType("TYPE1");
		req.setRouteType("ROUTE_A");
		req.setLoggedInUserId("user123");
		req.setAlternateApproverIds("approver1,approver2");
		req.setRouteNo(4001L);
		req.setFormId(5001L);
		req.setTitle("Transport Form");
		req.setSearchUserId(6001L);
		req.setStatusAbbrev("APP");
		req.setSearchDateFor("2026-02-19");
		req.setStartDate("2026-02-18");
		req.setEndDate("2026-02-20");
		req.setFormInfoType("INFO_TYPE");

		assertEquals(1001L, req.getFormNo());
		assertEquals(50, req.getPageSize());
		assertEquals(1, req.getPageNumber());
		assertEquals(2001L, req.getUserId());
		assertEquals("APP", req.getCallFrom());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("Display", req.getDisplayValue());
		assertEquals(3001L, req.getTransportReqId());
		assertEquals("TYPE1", req.getLookupType());
		assertEquals("ROUTE_A", req.getRouteType());
		assertEquals("user123", req.getLoggedInUserId());
		assertEquals("approver1,approver2", req.getAlternateApproverIds());
		assertEquals(4001L, req.getRouteNo());
		assertEquals(5001L, req.getFormId());
		assertEquals("Transport Form", req.getTitle());
		assertEquals(6001L, req.getSearchUserId());
		assertEquals("APP", req.getStatusAbbrev());
		assertEquals("2026-02-19", req.getSearchDateFor());
		assertEquals("2026-02-18", req.getStartDate());
		assertEquals("2026-02-20", req.getEndDate());
		assertEquals("INFO_TYPE", req.getFormInfoType());
	}

	@Test
	public void testParameterizedConstructor() {
		GetTransportRequest req = new GetTransportRequest(1002L, 25, 2, 2002L, "WEB", "KEY3,KEY4", "Display2", 3002L,
				"TYPE2", "ROUTE_B", "user456", "approver3,approver4", 4002L, 5002L, "Transport Form 2", 6002L, "PND",
				"2026-02-20", "2026-02-19", "2026-02-21", "INFO_TYPE_2", null);

		assertEquals(1002L, req.getFormNo());
		assertEquals(25, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(2002L, req.getUserId());
		assertEquals("WEB", req.getCallFrom());
		assertEquals("KEY3,KEY4", req.getConfigKeys());
		assertEquals("Display2", req.getDisplayValue());
		assertEquals(3002L, req.getTransportReqId());
		assertEquals("TYPE2", req.getLookupType());
		assertEquals("ROUTE_B", req.getRouteType());
		assertEquals("user456", req.getLoggedInUserId());
		assertEquals("approver3,approver4", req.getAlternateApproverIds());
		assertEquals(4002L, req.getRouteNo());
		assertEquals(5002L, req.getFormId());
		assertEquals("Transport Form 2", req.getTitle());
		assertEquals(6002L, req.getSearchUserId());
		assertEquals("PND", req.getStatusAbbrev());
		assertEquals("2026-02-20", req.getSearchDateFor());
		assertEquals("2026-02-19", req.getStartDate());
		assertEquals("2026-02-21", req.getEndDate());
		assertEquals("INFO_TYPE_2", req.getFormInfoType());
	}

	@Test
	void testToString() {
		GetTransportRequest req = new GetTransportRequest();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
