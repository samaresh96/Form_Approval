package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ConnectivityFormRequestParamsTest {

	@Test
	void testDefaultConstructorAndSettersGetters() {

		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		req.setFormNo(111L);
		req.setPageSize(10);
		req.setPageNumber(2);
		req.setUserId(1001L);
		req.setAlternateApproverIds("101,102");
		req.setCallFrom("WEB");
		req.setRouteNo(222L);
		req.setFormId(333L);
		req.setTitle("Test Form");
		req.setSearchUserId(444L);
		req.setStatusAbbrev("APP");
		req.setSearchDateFor("SUBMITTED");
		req.setStartDate("2026-01-01");
		req.setEndDate("2026-01-31");
		req.setBulkApproveUserType("ADMIN");
		req.setLookupType("ALL");
		req.setFormInfoType("DETAIL");
		req.setRoutedApproverId(555L);
		req.setConfigKeys("KEY1,KEY2");

		assertEquals(111L, req.getFormNo());
		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(1001L, req.getUserId());
		assertEquals("101,102", req.getAlternateApproverIds());
		assertEquals("WEB", req.getCallFrom());
		assertEquals(222L, req.getRouteNo());
		assertEquals(333L, req.getFormId());
		assertEquals("Test Form", req.getTitle());
		assertEquals(444L, req.getSearchUserId());
		assertEquals("APP", req.getStatusAbbrev());
		assertEquals("SUBMITTED", req.getSearchDateFor());
		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-01-31", req.getEndDate());
		assertEquals("ADMIN", req.getBulkApproveUserType());
		assertEquals("ALL", req.getLookupType());
		assertEquals("DETAIL", req.getFormInfoType());
		assertEquals(555L, req.getRoutedApproverId());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
	}

	@Test
	void testParameterizedConstructor() {

		ConnectivityFormRequestParams req =
				new ConnectivityFormRequestParams();

		assertNotNull(req);

		assertEquals(111L, req.getFormNo());
		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals(1001L, req.getUserId());
		assertEquals("101,102", req.getAlternateApproverIds());
		assertEquals("WEB", req.getCallFrom());
		assertEquals(222L, req.getRouteNo());
		assertEquals(333L, req.getFormId());
		assertEquals("Test Form", req.getTitle());
		assertEquals(444L, req.getSearchUserId());
		assertEquals("APP", req.getStatusAbbrev());
		assertEquals("SUBMITTED", req.getSearchDateFor());
		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-01-31", req.getEndDate());
		assertEquals("ADMIN", req.getBulkApproveUserType());
		assertEquals("ALL", req.getLookupType());
		assertEquals("DETAIL", req.getFormInfoType());
		assertEquals(555L, req.getRoutedApproverId());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
	}

	@Test
	void testToString() {

		ConnectivityFormRequestParams req =
				new ConnectivityFormRequestParams();

		String result = req.toString();

		assertNotNull(result);

		assertEquals(
				"ConnectivityFormRequestParams [formNo=111, pageSize=10, pageNumber=2, userId=1001, alternateApproverIds=101,102, callFrom=WEB, routeNo=222, formId=333, title=Test Form, searchUserId=444, statusAbbrev=APP, searchDateFor=SUBMITTED, startDate=2026-01-01, endDate=2026-01-31, bulkApproveUserType=ADMIN, lookupType=ALL, formInfoType=DETAIL, routedApproverId=555, configKeys=KEY1,KEY2]",
				result);
	}
}