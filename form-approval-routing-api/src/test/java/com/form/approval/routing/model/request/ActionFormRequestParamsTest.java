package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ActionFormRequestParamsTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ActionFormRequestParams params = new ActionFormRequestParams();

		params.setFormNo(101L);
		params.setPageSize(50);
		params.setPageNumber(2);
		params.setUserId(1001L);
		params.setAlternateApproverIds("2001,2002");
		params.setCallFrom("Web");
		params.setRouteNo(3001L);
		params.setFormId(4001L);
		params.setTitle("Form Title");
		params.setSearchUserId(5001L);
		params.setStatusAbbrev("APP");
		params.setSearchDateFor("2026-02-19");
		params.setStartDate("2026-02-01");
		params.setEndDate("2026-02-28");
		params.setBulkApproveUserType("Type1");
		params.setLookupType("LOOKUP");
		params.setFormInfoType("INFO");
		params.setConfigKeys("KEY1,KEY2");

		assertEquals(101L, params.getFormNo());
		assertEquals(50, params.getPageSize());
		assertEquals(2, params.getPageNumber());
		assertEquals(1001L, params.getUserId());
		assertEquals("2001,2002", params.getAlternateApproverIds());
		assertEquals("Web", params.getCallFrom());
		assertEquals(3001L, params.getRouteNo());
		assertEquals(4001L, params.getFormId());
		assertEquals("Form Title", params.getTitle());
		assertEquals(5001L, params.getSearchUserId());
		assertEquals("APP", params.getStatusAbbrev());
		assertEquals("2026-02-19", params.getSearchDateFor());
		assertEquals("2026-02-01", params.getStartDate());
		assertEquals("2026-02-28", params.getEndDate());
		assertEquals("Type1", params.getBulkApproveUserType());
		assertEquals("LOOKUP", params.getLookupType());
		assertEquals("INFO", params.getFormInfoType());
		assertEquals("KEY1,KEY2", params.getConfigKeys());
	}

	@Test
	public void testParameterizedConstructor() {
		ActionFormRequestParams params = new ActionFormRequestParams(102L, 25, 1, 2001L, "3001,3002", "Mobile", 4001L,
				5001L, "Another Form", 6001L, "PEND", "2026-03-15", "2026-03-01", "2026-03-31", "Type2", "LOOKUP2",
				"INFO2", 0, "KEY3,KEY4");

		assertEquals(102L, params.getFormNo());
		assertEquals(25, params.getPageSize());
		assertEquals(1, params.getPageNumber());
		assertEquals(2001L, params.getUserId());
		assertEquals("3001,3002", params.getAlternateApproverIds());
		assertEquals("Mobile", params.getCallFrom());
		assertEquals(4001L, params.getRouteNo());
		assertEquals(5001L, params.getFormId());
		assertEquals("Another Form", params.getTitle());
		assertEquals(6001L, params.getSearchUserId());
		assertEquals("PEND", params.getStatusAbbrev());
		assertEquals("2026-03-15", params.getSearchDateFor());
		assertEquals("2026-03-01", params.getStartDate());
		assertEquals("2026-03-31", params.getEndDate());
		assertEquals("Type2", params.getBulkApproveUserType());
		assertEquals("LOOKUP2", params.getLookupType());
		assertEquals("INFO2", params.getFormInfoType());
		assertEquals("KEY3,KEY4", params.getConfigKeys());
	}

	@Test
	void testToString() {
		ActionFormRequestParams params = new ActionFormRequestParams(1001L, 10, 2, 5001L, "WEB", null, 0, 0, "", 0,
				null, null, null, null, null, null, null, 0, null);

		String expected = "RequestParams{formNo=1001, pageSize=10, pageNumber=1, userId=5001, callFrom='WEB'}";

		assertEquals(expected, params.toString());
	}

}
