package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class IdsKeyValueTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		IdsKeyValue kv = new IdsKeyValue();

		kv.setKey("key1");
		kv.setValue("value1");

		assertEquals("key1", kv.getKey());
		assertEquals("value1", kv.getValue());
		assertEquals(7195734931586784896L, IdsKeyValue.getSerialversionuid());
	}

	@Test
	void testAllArgsConstructor() {
		IdsKeyValue kv = new IdsKeyValue("k2", "v2");

		assertEquals("k2", kv.getKey());
		assertEquals("v2", kv.getValue());
	}

	@Test
	void testToString() {
		IdsKeyValue kv = new IdsKeyValue("keyX", "valueY");
		String toStr = kv.toString();

		assertTrue(toStr.contains("key=keyX"));
		assertTrue(toStr.contains("value=valueY"));
	}
}