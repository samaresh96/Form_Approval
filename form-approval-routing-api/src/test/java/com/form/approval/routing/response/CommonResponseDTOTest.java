package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CommonResponseDTOTest {

	private CommonResponseDTO commonResponseDTO;

	@Before
	public void setUp() {
		commonResponseDTO = new CommonResponseDTO();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(commonResponseDTO);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<String> recordList = new ArrayList<>();
		recordList.add("Record1");
		recordList.add("Record2");

		CommonResponseDTO dto = new CommonResponseDTO(true, "Operation successful", "2026-01-16T12:00:00", configMap,
				recordList);

		assertTrue(dto.isSuccess());
		assertEquals("Operation successful", dto.getMessage());
		assertEquals("2026-01-16T12:00:00", dto.getAccessedOn());
		assertEquals(1, dto.getConfigList().size());
		assertEquals(2, dto.getRecords().size());
	}

	@Test
	public void testGettersAndSetters() {
		CommonResponseDTO commonResponseDTO = new CommonResponseDTO();
		commonResponseDTO.setSuccess(false);
		commonResponseDTO.setMessage("Failed operation");
		commonResponseDTO.setAccessedOn("2026-01-16T14:30:00");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key2", "value2");
		commonResponseDTO.setConfigList(configMap);

		List<String> records = new ArrayList<>();
		records.add("Rec1");
		commonResponseDTO.setRecords(records);

		commonResponseDTO.setValidCode(true);
		commonResponseDTO.setCount(5L);

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());
		commonResponseDTO.setUserList(userList);

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails());
		commonResponseDTO.setLookupList(lookupList);

		assertFalse(commonResponseDTO.isSuccess());
		assertEquals("Failed operation", commonResponseDTO.getMessage());
		assertEquals("2026-01-16T14:30:00", commonResponseDTO.getAccessedOn());
		assertEquals(1, commonResponseDTO.getConfigList().size());
		assertEquals(1, commonResponseDTO.getRecords().size());
		assertTrue(commonResponseDTO.isValidCode());
		assertEquals(5L, commonResponseDTO.getCount());
		assertEquals(1, commonResponseDTO.getUserList().size());
		assertEquals(1, commonResponseDTO.getLookupList().size());
	}

	
	@Test
	void testToString() {
		CommonResponseDTO response = new CommonResponseDTO(true, "Sample Message", null, null, null);
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, response.toString());
	}

}
