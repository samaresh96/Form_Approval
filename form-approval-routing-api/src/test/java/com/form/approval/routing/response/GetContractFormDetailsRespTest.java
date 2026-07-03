package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetContractFormDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetContractFormDetailsResp resp = new GetContractFormDetailsResp();

		// Use setters
		resp.setId(100L);
		resp.setCompanyName("ABC Corp");
		resp.setIndividual("John Doe");
		resp.setContractPeriod(12);
		resp.setBidNo(101);
		resp.setAccountNo("ACC12345");
		resp.setRate(5.5);
		resp.setAmount(5500.0);

		// Assertions
		assertEquals(100L, resp.getId());
		assertEquals("ABC Corp", resp.getCompanyName());
		assertEquals("John Doe", resp.getIndividual());
		assertEquals(12, resp.getContractPeriod());
		assertEquals(101, resp.getBidNo());
		assertEquals("ACC12345", resp.getAccountNo());
		assertEquals(5.5, resp.getRate(), 0.001);
		assertEquals(5500.0, resp.getAmount(), 0.001);
	}

	@Test
	public void testAllArgsConstructor() {
		GetContractFormDetailsResp resp = new GetContractFormDetailsResp(101L, "XYZ Ltd", "Jane Smith", 24, 102,
				"ACC67890", 6.5, 6500.0);

		// Assertions
		assertEquals(101L, resp.getId());
		assertEquals("XYZ Ltd", resp.getCompanyName());
		assertEquals("Jane Smith", resp.getIndividual());
		assertEquals(24, resp.getContractPeriod());
		assertEquals(102, resp.getBidNo());
		assertEquals("ACC67890", resp.getAccountNo());
		assertEquals(6.5, resp.getRate(), 0.001);
		assertEquals(6500.0, resp.getAmount(), 0.001);
	}

	@Test
	void testToString() {
		GetContractFormDetailsResp resp = new GetContractFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
