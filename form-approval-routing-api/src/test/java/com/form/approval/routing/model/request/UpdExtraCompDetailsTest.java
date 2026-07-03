package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UpdExtraCompDetailsTest {

	@Test
	void testNoArgsConstructor() {
		UpdExtraCompDetails obj = new UpdExtraCompDetails();
		assertNotNull(obj);
	}

	@Test
	void testSettersAndGetters() {

		UpdExtraCompDetails obj = new UpdExtraCompDetails();

		obj.setId(10L);
		obj.setSetsAfRefData(20L);

		assertEquals(10L, obj.getId());
		assertEquals(20L, obj.getSetsAfRefData());
	}

	@Test
	void testAllArgsConstructor() {

		UpdExtraCompDetails obj = new UpdExtraCompDetails(100L, 200L);

		assertEquals(100L, obj.getId());
		assertEquals(200L, obj.getSetsAfRefData());
	}

	@Test
	void testToString() {

		UpdExtraCompDetails obj = new UpdExtraCompDetails(1L, 2L);

		String result = obj.toString();

		assertNotNull(result);
		assertTrue(result.contains("id=1"));
		assertTrue(result.contains("setsAfRefData=2"));
	}
}