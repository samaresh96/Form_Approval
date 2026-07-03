package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class ConnectivityDetailRespTest {

    @Test
    void testDefaultConstructor() {
        ConnectivityDetailResp resp = new ConnectivityDetailResp();

        assertFalse(resp.isSuccess());
        assertNull(resp.getMessage());
        assertNull(resp.getAccessedOn());
        assertNull(resp.getConfigList());
        assertNull(resp.getConnectivityFormResp());
        assertEquals(0L, resp.getTotalCount());
        assertNull(resp.getLookupList());
        assertNull(resp.getFormList());
        assertNull(resp.getBulkApproveUserList());
    }

    @Test
    void testParameterizedConstructor() {
        Map<String, String> configMap = new HashMap<>();
        configMap.put("key1", "value1");

        List<GetConnectivityFormResp> connectivityForms = new ArrayList<>();
        List<LookupDetails> lookupList = new ArrayList<>();
        List<UserFormInfoResp> formList = new ArrayList<>();
        List<UserResponse> bulkApproveUserList = new ArrayList<>();

        ConnectivityDetailResp resp = new ConnectivityDetailResp(
                true, "Success", "2026-05-22",
                configMap, connectivityForms, 5L,
                lookupList, formList, bulkApproveUserList
        );

        assertTrue(resp.isSuccess());
        assertEquals("Success", resp.getMessage());
        assertEquals("2026-05-22", resp.getAccessedOn());
        assertEquals(1, resp.getConfigList().size());
        assertEquals(connectivityForms, resp.getConnectivityFormResp());
        assertEquals(5L, resp.getTotalCount());
        assertEquals(lookupList, resp.getLookupList());
        assertEquals(formList, resp.getFormList());
        assertEquals(bulkApproveUserList, resp.getBulkApproveUserList());
    }

    @Test
    void testGettersAndSetters() {
        ConnectivityDetailResp resp = new ConnectivityDetailResp();

        Map<String, String> configMap = new HashMap<>();
        configMap.put("k", "v");
        List<GetConnectivityFormResp> connectivityForms = new ArrayList<>();
        List<LookupDetails> lookupList = new ArrayList<>();
        List<UserFormInfoResp> formList = new ArrayList<>();
        List<UserResponse> bulkApproveUserList = new ArrayList<>();

        resp.setSuccess(true);
        resp.setMessage("Msg");
        resp.setAccessedOn("2026-05-22");
        resp.setConfigList(configMap);
        resp.setConnectivityFormResp(connectivityForms);
        resp.setTotalCount(10L);
        resp.setLookupList(lookupList);
        resp.setFormList(formList);
        resp.setBulkApproveUserList(bulkApproveUserList);

        assertTrue(resp.isSuccess());
        assertEquals("Msg", resp.getMessage());
        assertEquals("2026-05-22", resp.getAccessedOn());
        assertEquals(configMap, resp.getConfigList());
        assertEquals(connectivityForms, resp.getConnectivityFormResp());
        assertEquals(10L, resp.getTotalCount());
        assertEquals(lookupList, resp.getLookupList());
        assertEquals(formList, resp.getFormList());
        assertEquals(bulkApproveUserList, resp.getBulkApproveUserList());
    }

    @Test
    void testToString() {
        ConnectivityDetailResp resp = new ConnectivityDetailResp();
        String str = resp.toString();
        assertNotNull(str);
        assertTrue(str.contains("ConnectivityDetailResp"));
    }
}