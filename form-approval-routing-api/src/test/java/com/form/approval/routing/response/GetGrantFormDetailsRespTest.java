package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetGrantFormDetailsRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetGrantFormDetailsResp resp = new GetGrantFormDetailsResp();

		resp.setId(101L);
		resp.setFiscalYear(2024);
		resp.setGrantDescription("Research Grant");
		resp.setContactPeriod("2024-01-01 to 2024-12-31");
		resp.setGrantAmount(new BigDecimal("50000.00"));
		resp.setReceivingDept("Science Dept");
		resp.setAccountNo("ACC123");

		assertEquals(101L, resp.getId());
		assertEquals(2024, resp.getFiscalYear());
		assertEquals("Research Grant", resp.getGrantDescription());
		assertEquals("2024-01-01 to 2024-12-31", resp.getContactPeriod());
		assertEquals(new BigDecimal("50000.00"), resp.getGrantAmount());
		assertEquals("Science Dept", resp.getReceivingDept());
		assertEquals("ACC123", resp.getAccountNo());
	}

	@Test
	public void testParameterizedConstructor() {
		GetGrantFormDetailsResp resp = new GetGrantFormDetailsResp(202L, 2025, "Education Grant",
				"2025-01-01 to 2025-12-31", new BigDecimal("75000.00"), "Education Dept", "ACC456");

		assertEquals(202L, resp.getId());
		assertEquals(2025, resp.getFiscalYear());
		assertEquals("Education Grant", resp.getGrantDescription());
		assertEquals("2025-01-01 to 2025-12-31", resp.getContactPeriod());
		assertEquals(new BigDecimal("75000.00"), resp.getGrantAmount());
		assertEquals("Education Dept", resp.getReceivingDept());
		assertEquals("ACC456", resp.getAccountNo());
	}

	@Test
	void testToString() {
		GetGrantFormDetailsResp resp = new GetGrantFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
