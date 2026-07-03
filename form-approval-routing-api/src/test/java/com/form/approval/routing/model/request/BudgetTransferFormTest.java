package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferFormTest {

	@Test
	public void testDefaultConstructor() {
		BudgetTransferForm form = new BudgetTransferForm();
		assertNotNull(form);
	}

	@Test
	public void testParameterizedConstructor() {
		BudgetTransferForm form = new BudgetTransferForm(1L, "ACC001", "Test Description", 1000.50, 200.00, 300.00,
				"CR");

		assertEquals(1L, form.getBudgetTransferDetailID());
		assertEquals("ACC001", form.getAccount());
		assertEquals("Test Description", form.getDescription());
		assertEquals(1000.50, form.getAcBalance(), 0.001);
		assertEquals(200.00, form.getFromAmount(), 0.001);
		assertEquals(300.00, form.getToAmount(), 0.001);
		assertEquals("CR", form.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		BudgetTransferForm form = new BudgetTransferForm();

		form.setBudgetTransferDetailID(2L);
		form.setAccount("ACC002");
		form.setDescription("Another Description");
		form.setAcBalance(5000.00);
		form.setFromAmount(150.00);
		form.setToAmount(250.00);
		form.setIndicator("DR");

		assertEquals(2L, form.getBudgetTransferDetailID());
		assertEquals("ACC002", form.getAccount());
		assertEquals("Another Description", form.getDescription());
		assertEquals(5000.00, form.getAcBalance(), 0.001);
		assertEquals(150.00, form.getFromAmount(), 0.001);
		assertEquals(250.00, form.getToAmount(), 0.001);
		assertEquals("DR", form.getIndicator());
	}

	@Test
	void testToString() {
		BudgetTransferForm form = new BudgetTransferForm();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, form.toString());
	}

}
