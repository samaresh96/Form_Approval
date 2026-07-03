package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UpdExtraCompDetailsListTest {

	@Test
	void testNoArgsConstructorAndSetterGetter() {
		UpdExtraCompDetailsList obj = new UpdExtraCompDetailsList();

		List<UpdExtraCompDetails> list = new ArrayList<>();
		list.add(new UpdExtraCompDetails());

		obj.setUpdExtraCompDetailsList(list);

		assertEquals(list, obj.getUpdExtraCompDetailsList());
	}

	@Test
	void testAllArgsConstructor() {
		List<UpdExtraCompDetails> list = new ArrayList<>();
		list.add(new UpdExtraCompDetails());

		UpdExtraCompDetailsList obj = new UpdExtraCompDetailsList(list);

		assertEquals(list, obj.getUpdExtraCompDetailsList());
	}

	@Test
	void testToString() {
		List<UpdExtraCompDetails> list = new ArrayList<>();
		list.add(new UpdExtraCompDetails());

		UpdExtraCompDetailsList obj = new UpdExtraCompDetailsList(list);

		String result = obj.toString();

		assertTrue(result.contains("UpdExtraCompDetailsList"));
		assertTrue(result.contains("updExtraCompDetails"));
	}
}