package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetBudgetTransferFormReqTest {

	@Test
	public void testDefaultConstructor() {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();
		assertNotNull(req);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();

		req.setId(1L);
		req.setFormNo(1001L);
		req.setPageSize(50);
		req.setPageNumber(1);
		req.setUserId(2001L);
		req.setCallFrom("APP");
		req.setConfigKeys("KEY1,KEY2");
		req.setDisplayValue("Display");
		req.setRouteType("ROUTE_A");
		req.setLoggedInUserId("user123");
		req.setAlternateApproverIds("approver1,approver2");
		req.setRouteNo(3001L);
		req.setFormId(4001L);
		req.setTitle("Budget Form");
		req.setSearchUserId(5001L);
		req.setStatusAbbrev("APP");
		req.setSearchDateFor("2026-02-19");
		req.setStartDate("2026-02-18");
		req.setEndDate("2026-02-20");
		req.setLookupType("TYPE1");
		req.setFormInfoType("INFO_TYPE");

		assertEquals(1L, req.getId());
		assertEquals(1001L, req.getFormNo());
		assertEquals(50, req.getPageSize());
		assertEquals(1, req.getPageNumber());
		assertEquals(2001L, req.getUserId());
		assertEquals("APP", req.getCallFrom());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("Display", req.getDisplayValue());
		assertEquals("ROUTE_A", req.getRouteType());
		assertEquals("user123", req.getLoggedInUserId());
		assertEquals("approver1,approver2", req.getAlternateApproverIds());
		assertEquals(3001L, req.getRouteNo());
		assertEquals(4001L, req.getFormId());
		assertEquals("Budget Form", req.getTitle());
		assertEquals(5001L, req.getSearchUserId());
		assertEquals("APP", req.getStatusAbbrev());
		assertEquals("2026-02-19", req.getSearchDateFor());
		assertEquals("2026-02-18", req.getStartDate());
		assertEquals("2026-02-20", req.getEndDate());
		assertEquals("TYPE1", req.getLookupType());
		assertEquals("INFO_TYPE", req.getFormInfoType());
	}

	@Test
	public void testParameterizedConstructor() {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq(2L, 1002L, 25, 2, 2002L, "WEB", "KEY3,KEY4",
				"Display2", "ROUTE_B", "user456", "approver3,approver4", 3002L, 4002L, "Budget Form 2", 5002L, "PND",
				0, "2026-02-20", "2026-02-19", "2026-02-21", "TYPE2", "INFO_TYPE_2", null);

		assertEquals(2L, req.getId());
		assertEquals(1002L, req.getFormNo());
		assertEquals(25, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(2002L, req.getUserId());
		assertEquals("WEB", req.getCallFrom());
		assertEquals("KEY3,KEY4", req.getConfigKeys());
		assertEquals("Display2", req.getDisplayValue());
		assertEquals("ROUTE_B", req.getRouteType());
		assertEquals("user456", req.getLoggedInUserId());
		assertEquals("approver3,approver4", req.getAlternateApproverIds());
		assertEquals(3002L, req.getRouteNo());
		assertEquals(4002L, req.getFormId());
		assertEquals("Budget Form 2", req.getTitle());
		assertEquals(5002L, req.getSearchUserId());
		assertEquals("PND", req.getStatusAbbrev());
		assertEquals("2026-02-20", req.getSearchDateFor());
		assertEquals("2026-02-19", req.getStartDate());
		assertEquals("2026-02-21", req.getEndDate());
		assertEquals("TYPE2", req.getLookupType());
		assertEquals("INFO_TYPE_2", req.getFormInfoType());
	}

	@Test
	void testToString() {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
