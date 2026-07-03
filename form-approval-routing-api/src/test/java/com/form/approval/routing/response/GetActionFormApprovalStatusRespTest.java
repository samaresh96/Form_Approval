package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetActionFormApprovalStatusRespTest {

    @Test
    void testDefaultConstructor() {
        GetActionFormApprovalStatusResp resp = new GetActionFormApprovalStatusResp();

        assertEquals(0L, resp.getId());
        assertEquals(0L, resp.getFormNo());
        assertEquals(0L, resp.getRouteDetailId());
        assertEquals(0L, resp.getApproverId());
        assertNull(resp.getApproverName());
        assertEquals(0, resp.getRank());
        assertNull(resp.getApprovalStatus());
        assertNull(resp.getAprvStatusAbbrev());
        assertNull(resp.getFundStatus());
        assertEquals(0, resp.getNotification());
        assertEquals(0L, resp.getFormProgressApprover());
        assertEquals(0L, resp.getFormProgressAlternate());
        assertEquals(0, resp.getFormProgressStatus());
        assertNull(resp.getStatusUpdatedOn());
    }

    @Test
    void testParameterizedConstructor() {
        GetActionFormApprovalStatusResp resp = new GetActionFormApprovalStatusResp(
                1L, 101L, 201L, 301L, "Approver Name", 1, "APPROVED",
                "A", "FUNDED", 1, 401L, 501L, 2, "2026-05-22"
        );

        assertEquals(1L, resp.getId());
        assertEquals(101L, resp.getFormNo());
        assertEquals(201L, resp.getRouteDetailId());
        assertEquals(301L, resp.getApproverId());
        assertEquals("Approver Name", resp.getApproverName());
        assertEquals(1, resp.getRank());
        assertEquals("APPROVED", resp.getApprovalStatus());
        assertEquals("A", resp.getAprvStatusAbbrev());
        assertEquals("FUNDED", resp.getFundStatus());
        assertEquals(1, resp.getNotification());
        assertEquals(401L, resp.getFormProgressApprover());
        assertEquals(501L, resp.getFormProgressAlternate());
        assertEquals(2, resp.getFormProgressStatus());
        assertEquals("2026-05-22", resp.getStatusUpdatedOn());
    }

    @Test
    void testGettersAndSetters() {
        GetActionFormApprovalStatusResp resp = new GetActionFormApprovalStatusResp();

        resp.setId(2L);
        resp.setFormNo(102L);
        resp.setRouteDetailId(202L);
        resp.setApproverId(302L);
        resp.setApproverName("Another Approver");
        resp.setRank(2);
        resp.setApprovalStatus("PENDING");
        resp.setAprvStatusAbbrev("P");
        resp.setFundStatus("NOT_FUNDED");
        resp.setNotification(0);
        resp.setFormProgressApprover(402L);
        resp.setFormProgressAlternate(502L);
        resp.setFormProgressStatus(3);
        resp.setStatusUpdatedOn("2026-05-23");

        assertEquals(2L, resp.getId());
        assertEquals(102L, resp.getFormNo());
        assertEquals(202L, resp.getRouteDetailId());
        assertEquals(302L, resp.getApproverId());
        assertEquals("Another Approver", resp.getApproverName());
        assertEquals(2, resp.getRank());
        assertEquals("PENDING", resp.getApprovalStatus());
        assertEquals("P", resp.getAprvStatusAbbrev());
        assertEquals("NOT_FUNDED", resp.getFundStatus());
        assertEquals(0, resp.getNotification());
        assertEquals(402L, resp.getFormProgressApprover());
        assertEquals(502L, resp.getFormProgressAlternate());
        assertEquals(3, resp.getFormProgressStatus());
        assertEquals("2026-05-23", resp.getStatusUpdatedOn());
    }

    @Test
    void testToString() {
        GetActionFormApprovalStatusResp resp = new GetActionFormApprovalStatusResp(
                3L, 103L, 203L, 303L, "Test Approver", 3, "REJECTED",
                "R", "NOT_FUNDED", 1, 403L, 503L, 4, "2026-05-24"
        );

        String str = resp.toString();
        assertNotNull(str);
        assertTrue(str.contains("GetActionFormApprovalStatusResp"));
        assertTrue(str.contains("REJECTED"));
        assertTrue(str.contains("Test Approver"));
    }
}