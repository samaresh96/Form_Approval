package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.ObjectMapper;

class MenuRespTest {

	private final ObjectMapper objectMapper = new ObjectMapper();

	@Test
	void testGettersAndSetters() {
		MenuResp menu = new MenuResp();

		menu.setMenuShortName("MN01");
		menu.setNavigationPath("/home");
		menu.setMenuName("Home");
		menu.setPrivilege(true);
		menu.setRoutedActionForm(false);
		menu.setGenerateReport(true);
		menu.setBudgetTransfer(false);
		menu.setReceivedEmail(true);
		menu.setId(123L);
		menu.setType("MAIN");
		menu.setUrlPath("/main/home");

		assertEquals("MN01", menu.getMenuShortName());
		assertEquals("/home", menu.getNavigationPath());
		assertEquals("Home", menu.getMenuName());
		assertTrue(menu.isPrivilege());
		assertFalse(menu.isRoutedActionForm());
		assertTrue(menu.isGenerateReport());
		assertFalse(menu.isBudgetTransfer());
		assertTrue(menu.isReceivedEmail());
		assertEquals(123L, menu.getId());
		assertEquals("MAIN", menu.getType());
		assertEquals("/main/home", menu.getUrlPath());
	}

	@Test
	void testJsonSerialization() throws Exception {
		MenuResp menu = new MenuResp();
		menu.setMenuShortName("MN01");
		menu.setPrivilege(true);
		menu.setReceivedEmail(false);
		menu.setId(123L);
		menu.setType("MAIN");
		menu.setUrlPath("/main/home");

		String json = objectMapper.writeValueAsString(menu);

		assertTrue(json.contains("\"isPrivilege\":true"));
		assertTrue(json.contains("\"isReceivedEmail\":false"));
		assertTrue(json.contains("\"id\":123"));
		assertTrue(json.contains("\"type\":\"MAIN\""));
		assertTrue(json.contains("\"urlPath\":\"/main/home\""));
	}

	@Test
	void testJsonDeserialization() throws Exception {
		String json = "{" + "\"menuShortName\":\"MN01\"," + "\"navigationPath\":\"/home\"," + "\"menuName\":\"Home\","
				+ "\"isPrivilege\":true," + "\"isRoutedActionForm\":false," + "\"isGenerateReport\":true,"
				+ "\"isBudgetTransfer\":false," + "\"isReceivedEmail\":true," + "\"id\":123," + "\"type\":\"MAIN\","
				+ "\"urlPath\":\"/main/home\"" + "}";

		MenuResp menu = objectMapper.readValue(json, MenuResp.class);

		assertEquals("MN01", menu.getMenuShortName());
		assertEquals("/home", menu.getNavigationPath());
		assertEquals("Home", menu.getMenuName());
		assertTrue(menu.isPrivilege());
		assertFalse(menu.isRoutedActionForm());
		assertTrue(menu.isGenerateReport());
		assertFalse(menu.isBudgetTransfer());
		assertTrue(menu.isReceivedEmail());
		assertEquals(123L, menu.getId());
		assertEquals("MAIN", menu.getType());
		assertEquals("/main/home", menu.getUrlPath());
	}

	@Test
	void testToStringContainsAllFields() {
		MenuResp menu = new MenuResp("MN01", "/home", "Home", true, false, true, false, true, 123L, "MAIN",
				"/main/home");
		String str = menu.toString();

		assertTrue(str.contains("menuShortName=MN01"));
		assertTrue(str.contains("navigationPath=/home"));
		assertTrue(str.contains("menuName=Home"));
		assertTrue(str.contains("privilege=true"));
		assertTrue(str.contains("routedActionForm=false"));
		assertTrue(str.contains("generateReport=true"));
		assertTrue(str.contains("budgetTransfer=false"));
		assertTrue(str.contains("receivedEmail=true"));
		assertTrue(str.contains("id=123"));
		assertTrue(str.contains("type=MAIN"));
		assertTrue(str.contains("urlPath=/main/home"));
	}
}