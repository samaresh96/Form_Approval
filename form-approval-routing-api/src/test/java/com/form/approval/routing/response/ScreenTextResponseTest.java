package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.ObjectMapper;

class ScreenTextResponseTest {

	private final ObjectMapper objectMapper = new ObjectMapper();

	@Test
	void testDefaultConstructorAndSetters() {
		ScreenTextResponse response = new ScreenTextResponse();

		// Default values
		assertFalse(response.isSuccess());
		assertNull(response.getMessage());
		assertNull(response.getAccessedOn());
		assertNull(response.getScreenTexts());

		// Setting values
		Map<String, String> texts = new HashMap<>();
		texts.put("key1", "value1");

		response.setSuccess(true);
		response.setMessage("Success");
		response.setAccessedOn("2026-05-22T10:00:00Z");
		response.setScreenTexts(texts);

		assertTrue(response.isSuccess());
		assertEquals("Success", response.getMessage());
		assertEquals("2026-05-22T10:00:00Z", response.getAccessedOn());
		assertEquals(texts, response.getScreenTexts());
	}

	@Test
	void testParameterizedConstructor() {
		Map<String, String> texts = new HashMap<>();
		texts.put("key1", "value1");

		ScreenTextResponse response = new ScreenTextResponse(true, "Loaded", "2026-05-22T10:30:00Z", texts);

		assertTrue(response.isSuccess());
		assertEquals("Loaded", response.getMessage());
		assertEquals("2026-05-22T10:30:00Z", response.getAccessedOn());
		assertEquals(texts, response.getScreenTexts());
	}

	@Test
	void testToStringContainsAllFields() {
		Map<String, String> texts = new HashMap<>();
		texts.put("k", "v");

		ScreenTextResponse response = new ScreenTextResponse(true, "msg", "now", texts);
		String str = response.toString();

		assertTrue(str.contains("success=true"));
		assertTrue(str.contains("message=msg"));
		assertTrue(str.contains("accessedOn=now"));
		assertTrue(str.contains("screenTexts={k=v}"));
	}

	@Test
	void testJsonSerializationAndDeserialization() throws Exception {
		Map<String, String> texts = new HashMap<>();
		texts.put("key1", "value1");

		ScreenTextResponse response = new ScreenTextResponse(true, "Loaded", "2026-05-22T10:30:00Z", texts);

		// Serialize to JSON
		String json = objectMapper.writeValueAsString(response);
		assertTrue(json.contains("\"isSuccess\":true"));
		assertTrue(json.contains("\"message\":\"Loaded\""));
		assertTrue(json.contains("\"accessedOn\":\"2026-05-22T10:30:00Z\""));
		assertTrue(json.contains("\"screenTexts\":{\"key1\":\"value1\"}"));

		// Deserialize back
		ScreenTextResponse deserialized = objectMapper.readValue(json, ScreenTextResponse.class);
		assertTrue(deserialized.isSuccess());
		assertEquals("Loaded", deserialized.getMessage());
		assertEquals("2026-05-22T10:30:00Z", deserialized.getAccessedOn());
		assertEquals(texts, deserialized.getScreenTexts());
	}
}