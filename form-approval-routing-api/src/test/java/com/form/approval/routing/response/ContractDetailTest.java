package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContractDetailTest {

	@Test
	public void testNoArgsConstructor() {
		ContractDetail contractDetail = new ContractDetail();
		assertNotNull(contractDetail);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {
		ContractDetail contractDetail = new ContractDetail();

		assertEquals(1L, contractDetail.getId());
		assertEquals(10L, contractDetail.getFormNo());
		assertEquals("ABC Company", contractDetail.getCompanyName());
		assertEquals("John Doe", contractDetail.getIndividual());
		assertEquals(12, contractDetail.getContractPeriod());
		assertEquals(100, contractDetail.getBidNo());
		assertEquals("ACC123", contractDetail.getAccountNo());
		assertEquals(150.75, contractDetail.getRate(), "");
		assertEquals(5000.50, contractDetail.getAmount(), "");
	}

	@Test
	public void testSettersAndGetters() {
		ContractDetail contractDetail = new ContractDetail();

		contractDetail.setId(2L);
		contractDetail.setFormNo(20L);
		contractDetail.setCompanyName("XYZ Corp");
		contractDetail.setIndividual("Jane Smith");
		contractDetail.setContractPeriod("");
		contractDetail.setBidNo("200");
		contractDetail.setAccountNo("ACC456");
		contractDetail.setRate("");
		contractDetail.setAmount("");
		contractDetail.setIndicator("Y");

		assertEquals(2L, contractDetail.getId());
		assertEquals(20L, contractDetail.getFormNo());
		assertEquals("XYZ Corp", contractDetail.getCompanyName());
		assertEquals("Jane Smith", contractDetail.getIndividual());
		assertEquals(24, contractDetail.getContractPeriod());
		assertEquals(200, contractDetail.getBidNo());
		assertEquals("ACC456", contractDetail.getAccountNo());
		assertEquals(200.25, contractDetail.getRate(), "");
		assertEquals(10000.75, contractDetail.getAmount(), "");
		assertEquals("Y", contractDetail.getIndicator());
	}

	@Test
	void testToString() {
		ContractDetail contractDetail = new ContractDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, contractDetail.toString());
	}

}
