package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class ActionFormWrapperTest {

	@Test
	void testDefaultConstructor() {
		ActionFormWrapper wrapper = new ActionFormWrapper();

		assertFalse(wrapper.isStatus()); // default boolean is false
		assertNull(wrapper.getData());
		assertNull(wrapper.getMessage());
	}

	@Test
	void testParameterizedConstructor() {
		List<ActionFormData> dataList = new ArrayList<>();
		ActionFormWrapper wrapper = new ActionFormWrapper(true, dataList);

		assertTrue(wrapper.isStatus());
		assertEquals(dataList, wrapper.getData());
		assertNull(wrapper.getMessage()); // message is not set in this constructor
	}

	@Test
	void testSettersAndGetters() {
		ActionFormWrapper wrapper = new ActionFormWrapper();

		wrapper.setStatus(true);
		wrapper.setMessage("Test message");
		List<ActionFormData> dataList = new ArrayList<>();
		wrapper.setData(dataList);

		assertTrue(wrapper.isStatus());
		assertEquals("Test message", wrapper.getMessage());
		assertEquals(dataList, wrapper.getData());
	}

	@Test
	void testToString() {
		ActionFormWrapper wrapper = new ActionFormWrapper(true, new ArrayList<>());
		wrapper.setMessage("Test message");

		String str = wrapper.toString();
		assertTrue(str.contains("status=true"));
		assertTrue(str.contains("message=Test message"));
		assertTrue(str.contains("data=[]"));
	}
}