package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FormInfoReqTest {

	  @Test
	    public void testDefaultConstructor() {
	        FormInfoReq req = new FormInfoReq();
	        assertNotNull(req);
	    }

	    @Test
	    public void testParameterizedConstructor() {
	        FormInfoReq req = new FormInfoReq(
	                "FORM_TYPE_1",
	                "KEY1,KEY2"
	        );

	        assertEquals("FORM_TYPE_1", req.getFormInfoType());
	        assertEquals("KEY1,KEY2", req.getConfigKeys());
	    }

	    @Test
	    public void testGettersAndSetters() {
	        FormInfoReq req = new FormInfoReq();

	        req.setFormInfoType("FORM_TYPE_2");
	        req.setConfigKeys("KEY3");

	        assertEquals("FORM_TYPE_2", req.getFormInfoType());
	        assertEquals("KEY3", req.getConfigKeys());
	    }
	
	@Test
	void testToString() {
		 FormInfoReq req = new FormInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
