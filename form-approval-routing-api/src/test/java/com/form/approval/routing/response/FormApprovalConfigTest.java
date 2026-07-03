package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FormApprovalConfigTest {

	private FormApprovalConfig formApprovalConfig;

	@Before
	public void setUp() {
		formApprovalConfig = new FormApprovalConfig();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(formApprovalConfig);
	}

	@Test
	public void testParameterizedConstructor() {
		FormApprovalConfig config = new FormApprovalConfig(101, "CONFIG_KEY", "CONFIG_VALUE", true,
				"Test configuration");

		assertEquals(101, config.getConfigId());
		assertEquals("CONFIG_KEY", config.getConfigKey());
		assertEquals("CONFIG_VALUE", config.getConfigValue());
		assertTrue(config.isActive());
		assertEquals("Test configuration", config.getDescription());
	}

	@Test
	public void testGettersAndSetters() {
		FormApprovalConfig formApprovalConfig = new FormApprovalConfig(101, "CONFIG_KEY", "CONFIG_VALUE", true,
				"Test configuration");
		formApprovalConfig.setConfigId(202);
		formApprovalConfig.setConfigKey("NEW_KEY");
		formApprovalConfig.setConfigValue("NEW_VALUE");
		formApprovalConfig.setActive(false);
		formApprovalConfig.setDescription("Updated description");

		assertEquals(202, formApprovalConfig.getConfigId());
		assertEquals("NEW_KEY", formApprovalConfig.getConfigKey());
		assertEquals("NEW_VALUE", formApprovalConfig.getConfigValue());
		assertFalse(formApprovalConfig.isActive());
		assertEquals("Updated description", formApprovalConfig.getDescription());
	}

	@Test
	void testToString() {
		FormApprovalConfig config = new FormApprovalConfig(101, "CONFIG_KEY", "CONFIG_VALUE", true,
				"Test configuration");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, config.toString());
	}

}
