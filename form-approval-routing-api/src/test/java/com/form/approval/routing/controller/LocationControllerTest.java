package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.LocSumryResp;
import com.form.approval.routing.response.LocationDetailResp;
import com.form.approval.routing.response.LocationInfoResp;
import com.form.approval.routing.response.UpdateLocationResp;
import com.form.approval.routing.service.ILocationServiceImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class LocationControllerTest {
	@InjectMocks
	private LocationController locationController;
	@MockBean
	private ILocationServiceImpl ilocationServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		locationController = new LocationController(ilocationServiceImpl, msgService);
	}

	@Test
	void testGetLocationInfo() {
		when(ilocationServiceImpl.getLocationInfo(null)).thenReturn(new LocationInfoResp());
		locationController.getLocationInfo(null);
	}

	@Test
	void testGetLocationDetails() {
		when(ilocationServiceImpl.getLocationDetails(null)).thenReturn(new LocationDetailResp());
		locationController.getLocationDetails(null);
	}

	@Test
	void testUpdateLocationDetails() {
		when(ilocationServiceImpl.updateLocationDetails(null)).thenReturn(new UpdateLocationResp());
		locationController.updateLocationDetails(null);
	}

	@Test
	void testgetLocationSummery() {
		when(ilocationServiceImpl.getLocationSummery(null)).thenReturn(new LocSumryResp());
		locationController.getLocationSummery(null);
	}

}
