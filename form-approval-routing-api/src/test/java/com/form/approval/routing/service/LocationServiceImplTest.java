package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.LocSumryReq;
import com.form.approval.routing.model.request.LocationInfoReq;
import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.repo.LocationRepo;
import com.form.approval.routing.response.GetLocSumryResp;
import com.form.approval.routing.response.GetLocationResp;
import com.form.approval.routing.response.LocSumryResp;
import com.form.approval.routing.response.LocationDetailResp;
import com.form.approval.routing.response.LocationInfoResp;
import com.form.approval.routing.response.UpdateLocationResp;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class LocationServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private LocationRepo locationRepo;

	@InjectMocks
	private LocationServiceImpl locationServiceImpl;

	@Before
    public void setUp() {
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
        when(utility.printJson(any())).thenReturn("json");
    }

	@Test
	public void testgetLocationInfo_Success() throws SQLException {
		LocationInfoReq req = new LocationInfoReq();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(locationRepo.getLocationList(req.getLocationId(), req.getLocationName(), null, req.getPagesize(),
				req.getPagenumber())).thenReturn(Arrays.asList(new GetLocationResp()));

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getLocationListResp());
	}

	@Test
	public void testgetLocationInfo_SQLException() throws SQLException {
		LocationInfoReq req = new LocationInfoReq();
		when(locationRepo.getLocationList(req.getLocationId(), req.getLocationName(), null, req.getPagesize(),
				req.getPagenumber())).thenThrow(new SQLException());

		locationServiceImpl.getLocationInfo(req);
	}

	@Test
	public void testgetLocationDetails_Success() throws SQLException {
		LocationInfoReq req = new LocationInfoReq();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(locationRepo.getLocationList(req.getLocationId(), req.getLocationName(), null, req.getPagesize(),
				req.getPagenumber())).thenReturn(Arrays.asList(new GetLocationResp()));
		when(locationRepo.getLocationCount(req.getLocationId(), req.getLocationName(), null))
				.thenReturn(Arrays.asList(56L));

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getLocationList());
		assertNotNull(response.getTotalCount());
	}

	@Test
	public void testgetLocationDetails_SQLException() throws SQLException {
		LocationInfoReq req = new LocationInfoReq();
		when(locationRepo.getLocationList(req.getLocationId(), req.getLocationName(), null, req.getPagesize(),
				req.getPagenumber())).thenThrow(new SQLException());

		locationServiceImpl.getLocationDetails(req);
	}

	@Test
	public void testupdateLocationDetails_Success() throws SQLException {
		UpdateLocationReq req = new UpdateLocationReq();

		when(locationRepo.updateLocation(req)).thenReturn(Arrays.asList(56L));

		UpdateLocationResp response = locationServiceImpl.updateLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getId());
	}

	@Test
	public void testupdateLocationDetails_SQLException() throws SQLException {
		UpdateLocationReq req = new UpdateLocationReq();
		when(locationRepo.updateLocation(req)).thenThrow(new SQLException());

		locationServiceImpl.updateLocationDetails(req);
	}

	@Test
	public void testgetLocationSummery_Success() throws SQLException {
		LocSumryReq req = new LocSumryReq();

		when(locationRepo.getLocationSummry(req.getLocationId())).thenReturn(Arrays.asList(new GetLocSumryResp()));

		LocSumryResp response = locationServiceImpl.getLocationSummery(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getLocationList());
	}

	@Test
	public void testgetLocationSummery_SQLException() throws SQLException {
		LocSumryReq req = new LocSumryReq();
		when(locationRepo.getLocationSummry(req.getLocationId())).thenThrow(new SQLException());

		locationServiceImpl.getLocationSummery(req);
	}

	@Test
	public void testgetLocationInfo_ConfigKeysPresent() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("KEY1,KEY2"); // 🔥 IMPORTANT LINE

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new GetLocationResp()));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());

		verify(utility).getConfigList("KEY1,KEY2"); // 🔥 coverage verification
	}

	@Test
	public void testgetLocationInfo_ConfigKeysBlank() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys(""); // or null

		when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new GetLocationResp()));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);

		verify(utility, never()).getConfigList(anyString()); // 🔥 important
	}

	@Test
	public void testgetLocationInfo_NoDataFound() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("KEY1");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		// 🔥 IMPORTANT: return EMPTY LIST to trigger ELSE block
		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getLocationListResp());

		// empty list should be returned
		assertTrue(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	void testUpdateLocationDetails_alreadyExists() throws SQLException {

		UpdateLocationReq req = new UpdateLocationReq();
		req.setLocationId(1);
		req.setLocationCode("LOC1");

		// 🔥 trigger -1 case
		when(locationRepo.updateLocation(req)).thenReturn(Collections.singletonList(-1L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		UpdateLocationResp response = locationServiceImpl.updateLocationDetails(req);

		assertNotNull(response);
		assertFalse(response.isSuccess());

		// message should be "already exists"
		assertEquals(Constant.getMessageMap().get(Constant.ULD_LAE), response.getMessage());

		verify(locationRepo).updateLocation(req);
	}

	@Test
	void testUpdateLocationDetails_updateFailed() throws SQLException {

		UpdateLocationReq req = new UpdateLocationReq();
		req.setLocationId(1);
		req.setLocationCode("LOC1");

		// 🔥 trigger failure case (NOT 1, NOT -1)
		when(locationRepo.updateLocation(req)).thenReturn(Collections.singletonList(0L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		UpdateLocationResp response = locationServiceImpl.updateLocationDetails(req);

		assertNotNull(response);
		assertFalse(response.isSuccess());

		assertEquals(Constant.getMessageMap().get(Constant.ULD_UTU), response.getMessage());

		verify(locationRepo).updateLocation(req);
	}

	@Test
	public void testgetLocationInfo_noDataFound_elseBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEY1");

		// config mock
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertNotNull(response.getLocationListResp());
		assertTrue(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	public void testgetLocationInfo_elseBranchCoverage() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEYS");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertTrue(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	public void testgetLocationDetails_ifBranch_success() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEY");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new GetLocationResp()));

		when(locationRepo.getLocationCount(any(), any(), any())).thenReturn(Arrays.asList(5L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(5L, response.getTotalCount());
	}

	@Test
	public void testgetLocationDetails_elseBranch_noData() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEY");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(locationRepo.getLocationCount(any(), any(), any())).thenReturn(Arrays.asList(0L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertTrue(response.getLocationList().isEmpty());
		assertEquals(0L, response.getTotalCount());
	}

	@Test
	public void testgetLocationInfo_configKeysPresent() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("KEY1,KEY2");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);

		verify(utility).getConfigList("KEY1,KEY2");
	}

	@Test
	public void testgetLocationInfo_configKeysBlank() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("");

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		locationServiceImpl.getLocationInfo(req);

		verify(utility, never()).getConfigList(anyString());
	}

	@Test
	public void testgetLocationDetails_ifBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEYS");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new GetLocationResp()));

		when(locationRepo.getLocationCount(any(), any(), any())).thenReturn(Arrays.asList(10L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertEquals(10L, response.getTotalCount());
	}

	@Test
	public void testgetLocationDetails_elseBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEYS");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(locationRepo.getLocationCount(any(), any(), any())).thenReturn(Arrays.asList(0L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertTrue(response.getLocationList().isEmpty());
		assertEquals(0L, response.getTotalCount());
	}

	@Test
	void testPrintJsonNotNull() throws SQLException {

	    when(utility.printJson(any())).thenReturn("json");

	    when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
	            .thenReturn(Collections.emptyList());

	    locationServiceImpl.getLocationInfo(new LocationInfoReq());

	    verify(utility, atLeastOnce()).printJson(any());
	}

	@Test
	void testPrintJsonNull() throws SQLException {

	    when(utility.printJson(any())).thenReturn(null);

	    when(locationRepo.getLocationList(any(), any(), any(), any(), any()))
	            .thenReturn(Collections.emptyList());

	    locationServiceImpl.getLocationInfo(new LocationInfoReq());

	    verify(utility, atLeastOnce()).printJson(any());
	}

	@Test
	void testGetLocationInfo_ifBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("KEY1");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		// NON EMPTY LIST
		List<GetLocationResp> list = Arrays.asList(new GetLocationResp());

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(list);

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);

		// COVER IF BRANCH
		assertTrue(response.isSuccess());

		assertEquals(Constant.getMessageMap().get(Constant.GBTF_RFS), response.getMessage());

		assertFalse(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	void testGetLocationInfo_elseBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setConfigKeys("KEY1");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		// EMPTY LIST -> ELSE branch
		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);

		// COVER ELSE BRANCH
		assertTrue(response.isSuccess());

		assertEquals(Constant.getMessageMap().get(Constant.GBTF_RNS), response.getMessage());

		assertTrue(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	void testUpdateLocationDetails_elseBranch_updateFailed() throws SQLException {

		UpdateLocationReq req = new UpdateLocationReq();
		req.setLocationId(1);
		req.setLocationCode("LOC1");

		// triggers ELSE branch
		when(locationRepo.updateLocation(req)).thenReturn(Collections.singletonList(0L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		UpdateLocationResp response = locationServiceImpl.updateLocationDetails(req);

		assertNotNull(response);

		assertFalse(response.isSuccess());

		assertEquals(Constant.getMessageMap().get(Constant.ULD_UTU), response.getMessage());

		assertEquals(0L, response.getId());

		verify(locationRepo).updateLocation(req);
	}

	@Test
	void testGetLocationDetails_ifBranch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEYS");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		List<GetLocationResp> locationList = Arrays.asList(new GetLocationResp());

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(locationList);

		when(locationRepo.getLocationCount(any(), any(), any())).thenReturn(Arrays.asList(10L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		LocationDetailResp response = locationServiceImpl.getLocationDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertEquals(Constant.getMessageMap().get(Constant.GBTF_RFS), response.getMessage());

		assertEquals(10L, response.getTotalCount());
		assertFalse(response.getLocationList().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
		verify(locationRepo).getLocationCount(any(), any(), any());
	}

	@Test
	void testUpdateLocationDetails_SQLExceptionCatch() throws SQLException {

		UpdateLocationReq req = new UpdateLocationReq();

		when(locationRepo.updateLocation(req)).thenThrow(new SQLException("DB ERROR"));

		assertThrows(FormApprovalException.class, () -> {
			locationServiceImpl.updateLocationDetails(req);
		});

		verify(locationRepo).updateLocation(req);

		when(locationRepo.updateLocation(any())).thenThrow(new SQLException());

		assertThrows(FormApprovalException.class,
				() -> locationServiceImpl.updateLocationDetails(new UpdateLocationReq()));
	}

	@Test
	void testGetLocationSummery_elseBranch() throws SQLException {

		LocSumryReq req = new LocSumryReq();
		req.setLocationId(10);

		when(locationRepo.getLocationSummry(any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocSumryResp response = locationServiceImpl.getLocationSummery(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.GBTF_RNS), response.getMessage());
		assertTrue(response.getLocationList().isEmpty());

		verify(locationRepo).getLocationSummry(any());

		when(locationRepo.getLocationSummry(any())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		LocSumryResp res = locationServiceImpl.getLocationSummery(new LocSumryReq());

		assertTrue(res.getLocationList().isEmpty());
	}

	@Test
	void test_getLocationInfo_sqlException_branch() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenThrow(new SQLException("DB error"));

		FormApprovalException ex = assertThrows(FormApprovalException.class, () -> {
			locationServiceImpl.getLocationInfo(req);
		});

		assertNotNull(ex);
	}

	@Test
	void test_getLocationInfo_else_branch_coverage() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();
		req.setLocationId(1);
		req.setLocationName("Test");
		req.setLocationCode("LOC");
		req.setConfigKeys("KEY");

		when(utility.printJson(any())).thenReturn("json");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenReturn(Collections.emptyList()); // 🔥
																													// FORCE
																													// ELSE

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		LocationInfoResp response = locationServiceImpl.getLocationInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		// 🔥 PROVES ELSE BLOCK EXECUTED
		assertTrue(response.getLocationListResp().isEmpty());

		verify(locationRepo).getLocationList(any(), any(), any(), any(), any());
	}

	@Test
	void testGetLocationInfo_SQLException() throws SQLException {

		LocationInfoReq req = new LocationInfoReq();

		when(locationRepo.getLocationList(any(), any(), any(), any(), any())).thenThrow(new SQLException("DB error"));

		assertThrows(FormApprovalException.class, () -> locationServiceImpl.getLocationInfo(req));
	}

}
