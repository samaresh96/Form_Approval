package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LocSumryRespTest {

	@Test
	public void testNoArgsConstructor() {
		LocSumryResp resp = new LocSumryResp();
		assertNotNull(resp);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		LocSumryResp locSumryResp = new LocSumryResp();
		locSumryResp.setSuccess(true);
		locSumryResp.setMessage("Summary fetched");
		locSumryResp.setAccessedOn("2026-02-19");

		List<GetLocSumryResp> locations = new ArrayList<>();
		locations.add(new GetLocSumryResp(101L, "Location1", null, null, null));
		locations.add(new GetLocSumryResp(102L, "Location2", null, null, null));

		locSumryResp.setLocationList(locations);

		assertTrue(locSumryResp.isSuccess());
		assertEquals("Summary fetched", locSumryResp.getMessage());
		assertEquals("2026-02-19", locSumryResp.getAccessedOn());
		assertEquals(2, locSumryResp.getLocationList().size());
		assertEquals("Location1", locSumryResp.getLocationList().get(0).getState());
	}

	@Test
	public void testParameterizedConstructor() {
		List<GetLocSumryResp> locations = new ArrayList<>();
		locations.add(new GetLocSumryResp(201L, "LocA", null, null, null));
		locations.add(new GetLocSumryResp(202L, "LocB", null, null, null));

		LocSumryResp resp = new LocSumryResp(true, "Fetched", "2026-02-20", locations);

		assertTrue(resp.isSuccess());
		assertEquals("Fetched", resp.getMessage());
		assertEquals("2026-02-20", resp.getAccessedOn());
		assertEquals(2, resp.getLocationList().size());
		assertEquals("LocA", resp.getLocationList().get(0).getState());
	}

	@Test
	void testToString() {
		List<GetLocSumryResp> locations = new ArrayList<>();
		locations.add(new GetLocSumryResp(301L, "LocX", null, null, null));

		LocSumryResp resp = new LocSumryResp(true, "Message", "2026-02-21", locations);

		String toStr = resp.toString();

		// Check that all key fields appear in the toString output
		assertTrue(toStr.contains("success=true"));
		assertTrue(toStr.contains("message=Message"));
		assertTrue(toStr.contains("accessedOn=2026-02-21"));
		assertTrue(toStr.contains("locationList=" + locations));
	}
}