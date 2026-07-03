package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetApprovalStatusRespTest {

	@Test
	public void testConstructorAndGetters() {
		GetApprovalStatusResp resp = new GetApprovalStatusResp(1L, 1001L, 2001L, 3001L, "John Doe", 1, "APPROVED",
				"FUNDED", 1, 4001L, 5001L, 2, "2024-01-01");

		assertEquals(1L, resp.getId());
		assertEquals(1001L, resp.getFormNo());
		assertEquals(2001L, resp.getRouteDetailId());
		assertEquals(3001L, resp.getApproverId());
		assertEquals("John Doe", resp.getApproverName());
		assertEquals(1, resp.getRank());
		assertEquals("APPROVED", resp.getApprovalStatus());
		assertEquals("FUNDED", resp.getFundStatus());
		assertEquals(1, resp.getNotification());
		assertEquals(4001L, resp.getFormProgressApprover());
		assertEquals(5001L, resp.getFormProgressAlternate());
		assertEquals(2, resp.getFormProgressStatus());
		assertEquals("2024-01-01", resp.getStatusUpdatedOn());
	}

	@Test
	public void testSettersAndGetters() {
		GetApprovalStatusResp resp = new GetApprovalStatusResp();

		resp.setId(2L);
		resp.setFormNo(1002L);
		resp.setRouteDetailId(2002L);
		resp.setApproverId(3002L);
		resp.setApproverName("Jane Smith");
		resp.setRank(2);
		resp.setApprovalStatus("PENDING");
		resp.setFundStatus("NOT_FUNDED");
		resp.setNotification(0);
		resp.setFormProgressApprover(4002L);
		resp.setFormProgressAlternate(5002L);
		resp.setFormProgressStatus(1);
		resp.setStatusUpdatedOn("2024-02-01");

		assertEquals(2L, resp.getId());
		assertEquals(1002L, resp.getFormNo());
		assertEquals(2002L, resp.getRouteDetailId());
		assertEquals(3002L, resp.getApproverId());
		assertEquals("Jane Smith", resp.getApproverName());
		assertEquals(2, resp.getRank());
		assertEquals("PENDING", resp.getApprovalStatus());
		assertEquals("NOT_FUNDED", resp.getFundStatus());
		assertEquals(0, resp.getNotification());
		assertEquals(4002L, resp.getFormProgressApprover());
		assertEquals(5002L, resp.getFormProgressAlternate());
		assertEquals(1, resp.getFormProgressStatus());
		assertEquals("2024-02-01", resp.getStatusUpdatedOn());
	}

	@Test
	void testToString() {
		GetApprovalStatusResp approvalStatusResp = new GetApprovalStatusResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, approvalStatusResp.toString());
	}
}
