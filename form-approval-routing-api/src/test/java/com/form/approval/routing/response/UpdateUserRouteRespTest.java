package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.UpdateUserRouteReq;

@SpringBootTest
class UpdateUserRouteRespTest {

	@Test
	public void testConstructor() {
		List<UpdateUserRouteReq> userRouteList = new ArrayList<>();
		userRouteList.add(new UpdateUserRouteReq());
		userRouteList.add(new UpdateUserRouteReq());

		UpdateUserRouteResp resp = new UpdateUserRouteResp(userRouteList);

		assertNotNull(resp);
		assertNotNull(resp.getUserRouteList());
		assertEquals(2, resp.getUserRouteList().size());
		assertEquals(userRouteList, resp.getUserRouteList());
	}

	@Test
	public void testSetterAndGetter() {
		UpdateUserRouteResp resp = new UpdateUserRouteResp(null);

		List<UpdateUserRouteReq> userRouteList = new ArrayList<>();
		userRouteList.add(new UpdateUserRouteReq());

		resp.setUserRouteList(userRouteList);

		assertNotNull(resp.getUserRouteList());
		assertEquals(1, resp.getUserRouteList().size());
	}

	@Test
	void testToString() {
		UpdateUserRouteResp resp = new UpdateUserRouteResp(null);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
