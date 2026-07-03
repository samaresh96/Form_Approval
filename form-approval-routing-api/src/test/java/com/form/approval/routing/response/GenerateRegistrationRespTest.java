package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GenerateRegistrationRespTest {

	@Test
	public void testDefaultConstructorAndSetterGetter() {
		GenerateRegistrationResp resp = new GenerateRegistrationResp();

		resp.setId(123L);

		assertEquals(123L, resp.getId());
	}

	@Test
	public void testParameterizedConstructor() {
		GenerateRegistrationResp resp = new GenerateRegistrationResp(789L);
		assertEquals(789L, resp.getId());
	}

	@Test
	void testToString() {
		GenerateRegistrationResp resp = new GenerateRegistrationResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}

}
