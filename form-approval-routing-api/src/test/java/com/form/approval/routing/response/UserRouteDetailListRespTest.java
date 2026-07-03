package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserRouteDetailListRespTest {

	private UserRouteDetailListResp resp;

	@Before
	public void setUp() {
		resp = new UserRouteDetailListResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		UserRouteDetailListResp response = new UserRouteDetailListResp(1L, 10, 100L, "EMP123", "John Doe",
				"Approval Description", "ABC");

		assertEquals(1L, response.getId());
		assertEquals(10, response.getRank());
		assertEquals(100L, response.getApproverId());
		assertEquals("EMP123", response.getApproverEmpId());
		assertEquals("John Doe", response.getApproverName());
		assertEquals("Approval Description", response.getDescription());
	}

	@Test
	public void testGettersAndSetters() {
		UserRouteDetailListResp resp = new UserRouteDetailListResp();
		resp.setId(2L);
		resp.setRank(5);
		resp.setApproverId(200L);
		resp.setApproverEmpId("EMP456");
		resp.setApproverName("Jane Smith");
		resp.setDescription("New Description");

		assertEquals(2L, resp.getId());
		assertEquals(5, resp.getRank());
		assertEquals(200L, resp.getApproverId());
		assertEquals("EMP456", resp.getApproverEmpId());
		assertEquals("Jane Smith", resp.getApproverName());
		assertEquals("New Description", resp.getDescription());
	}

	@Test
	void testToString() {
		UserRouteDetailListResp resp = new UserRouteDetailListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
