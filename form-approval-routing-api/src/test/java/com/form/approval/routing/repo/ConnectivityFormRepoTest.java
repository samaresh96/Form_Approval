package com.form.approval.routing.repo;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.response.ConnectivityFormDetailsResp;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetAdditionalAccessDetailsResp;
import com.form.approval.routing.response.GetBudgetTransferFormResp;
import com.form.approval.routing.response.GetClerkAccessDetailsResp;
import com.form.approval.routing.response.GetConnectivityApprovalStatusResp;
import com.form.approval.routing.response.GetConnectivityFormInfoResp;
import com.form.approval.routing.response.GetEmpLocDetailsResp;
import com.form.approval.routing.response.GetNurseAccessDetailsResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Utility;

class ConnectivityFormRepoTest {

	private ConnectivityFormRepo connectivityFormRepo;

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplate;

	@Mock
	private Utility utility;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.initMocks(this);
		connectivityFormRepo = new ConnectivityFormRepo(jdbcTemplate, utility);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferForm() throws Exception {
		ConnectivityFormRequestParams connectivityFormRequestParams = new ConnectivityFormRequestParams();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<ConnectivityFormDetailsResp> rowMapper = (RowMapper<ConnectivityFormDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<ConnectivityFormDetailsResp> users = new ArrayList<ConnectivityFormDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getConnectivityFormDetailsRepo(connectivityFormRequestParams);
	}

	@Test
	void testGetConnectivityFormDetailsRepo_Exception() {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Object>>any()))
				.thenThrow(new RuntimeException("DB Error"));

		assertThrows(Exception.class, () -> connectivityFormRepo.getConnectivityFormDetailsRepo(request));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetConnectivityFormDetailsRepoCount() throws Exception {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					when(rs.getLong("count")).thenReturn(25L);

					List<Long> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));

					return list;
				});

		List<Long> response = connectivityFormRepo.getConnectivityFormDetailsRepoCount(request);

		assertEquals(1, response.size());
		assertEquals(25L, response.get(0));
	}

	@Test
	void testGetConnectivityFormDetailsRepoCount_Exception() {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Object>>any()))
				.thenThrow(new RuntimeException("DB Exception"));

		assertThrows(Exception.class, () -> connectivityFormRepo.getConnectivityFormDetailsRepoCount(request));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBulkUserList() throws Exception {

		when(jdbcTemplate.query(anyString(), anyMap(),
				ArgumentMatchers.<RowMapper<UserResponse>>any()))
						.thenAnswer(invocation -> {

							RowMapper<UserResponse> rowMapper =
									(RowMapper<UserResponse>) invocation.getArgument(2);

							ResultSet rs = Mockito.mock(ResultSet.class);

							when(rs.getLong("id")).thenReturn(1L);
							when(rs.getString("user_id")).thenReturn("EMP001");
							when(rs.getString("user_name")).thenReturn("Test User");
							when(rs.getString("display_value")).thenReturn("EMP001 - Test User");
							when(rs.getString("user_type")).thenReturn("EMP");
							when(rs.getString("description")).thenReturn("Description");

							List<UserResponse> list = new ArrayList<>();
							list.add(rowMapper.mapRow(rs, 0));

							return list;
						});

		List<UserResponse> response =
				connectivityFormRepo.getBulkUserList("EMP", "1,2");

		assertEquals(1, response.size());
	}

	@Test
	void testGetBulkUserList_Exception() {

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Object>>any()))
				.thenThrow(new RuntimeException("DB Error"));

		assertThrows(Exception.class,
				() -> connectivityFormRepo.getBulkUserList("EMP", "1,2"));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetConnectivityFormInfo() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetConnectivityFormInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetConnectivityFormInfoResp> rowMapper = (RowMapper<GetConnectivityFormInfoResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<GetConnectivityFormInfoResp> users = new ArrayList<GetConnectivityFormInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getConnectivityFormInfo(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetConnectivityFormInfoExcp() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetConnectivityFormInfoResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		connectivityFormRepo.getConnectivityFormInfo(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetNurseAccessDetails() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetNurseAccessDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetNurseAccessDetailsResp> rowMapper = (RowMapper<GetNurseAccessDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetNurseAccessDetailsResp> users = new ArrayList<GetNurseAccessDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getNurseAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetNurseAccessDetailsExcp() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetNurseAccessDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		connectivityFormRepo.getNurseAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetClerkAccessDetails() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetClerkAccessDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetClerkAccessDetailsResp> rowMapper = (RowMapper<GetClerkAccessDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetClerkAccessDetailsResp> users = new ArrayList<GetClerkAccessDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getClerkAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetClerkAccessDetailsExcp() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetClerkAccessDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		connectivityFormRepo.getClerkAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAdditionalAccessDetails() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetAdditionalAccessDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetAdditionalAccessDetailsResp> rowMapper = (RowMapper<GetAdditionalAccessDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetAdditionalAccessDetailsResp> users = new ArrayList<GetAdditionalAccessDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getAdditionalAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAdditionalAccessDetailsExcp() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetAdditionalAccessDetailsResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		connectivityFormRepo.getAdditionalAccessDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmpLocDetails() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetEmpLocDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetEmpLocDetailsResp> rowMapper = (RowMapper<GetEmpLocDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetEmpLocDetailsResp> users = new ArrayList<GetEmpLocDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		connectivityFormRepo.getEmpLocDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmpLocDetailsExcp() throws Exception {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetEmpLocDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		connectivityFormRepo.getEmpLocDetails(56L);
	}

	@Test
	void testUpdateConnectivityForm_successPath() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		req.setEmployeeLocationDetailList(new ArrayList<>());
		req.setNurseAccessList(new ArrayList<>());
		req.setClerkAccessList(new ArrayList<>());
		req.setAdditionalAccessList(new ArrayList<>());

		req.setLoggedInUserId(""); // IMPORTANT → avoids AES.decrypt

		when(utility.stringToXmlFormat(any())).thenReturn("<xml/>");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> mapper = invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);
					when(rs.getLong("tag_id")).thenReturn(1L);

					List<Long> list = new ArrayList<>();
					list.add(mapper.mapRow(rs, 0));

					return list;
				});

		List<Long> result = connectivityFormRepo.updateConnectivityForm(req);

		assertEquals(1, result.size());
	}

	@Test
	void debug_testMethodCalled() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		System.out.println("BEFORE CALL");

		when(utility.stringToXmlFormat(any())).thenReturn("<xml/>");
		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Object>>any()));

		connectivityFormRepo.updateConnectivityForm(req);

		System.out.println("AFTER CALL");
	}

	@Test
	void testUpdateConnectivityFormStatusMultipleRepo_emptyUser() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("");
		req.setFormNos("1,2");
		req.setComment("test");
		req.setIndicator("U");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> mapper = invocation.getArgument(2);

					ResultSet rs = mock(ResultSet.class);
					when(rs.getLong("ret_val")).thenReturn(10L);

					return ArrayList(mapper.mapRow(rs, 0));
				});

		List<Long> result = connectivityFormRepo.updateConnectivityFormStatusMultipleRepo(req);

		assertEquals(1, result.size());
		assertEquals(10L, result.get(0));
	}

	private Object ArrayList(Long mapRow) {
		// TODO Auto-generated method stub
		return null;
	}

	@Test
	void testUpdateConnectivityFormStatusMultipleRepo_withUser() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("encryptedValue");
		req.setFormNos("1,2");
		req.setComment("test");
		req.setIndicator("U");

	}

	@Test
	void testUpdateConnectivityFormStatusMultipleRepo_exception() {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenThrow(new RuntimeException("DB error"));

		assertThrows(Exception.class, () -> connectivityFormRepo.updateConnectivityFormStatusMultipleRepo(req));
	}

	@Test
	void testUpdateConnectivityStatusRepo_emptyUser() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("");
		req.setFormNo(1L);
		req.setComment("test");
		req.setIndicator("U");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> mapper = invocation.getArgument(2);

					ResultSet rs = mock(ResultSet.class);
					when(rs.getLong("_tag_id")).thenReturn(101L);

					return Arrays.asList(mapper.mapRow(rs, 0));
				});

		List<Long> result = connectivityFormRepo.updateConnectivityStatusRepo(req);

		assertEquals(1, result.size());
		assertEquals(101L, result.get(0));
	}

	@Test
	void testUpdateConnectivityStatusRepo_withUserId() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("encrypted");
		req.setFormNo(1L);
		req.setComment("test");
		req.setIndicator("U");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> mapper = invocation.getArgument(2);

					ResultSet rs = mock(ResultSet.class);
					when(rs.getLong("_tag_id")).thenReturn(202L);

					return Arrays.asList(mapper.mapRow(rs, 0));
				});

		List<Long> result = connectivityFormRepo.updateConnectivityStatusRepo(req);

		assertEquals(1, result.size());
	}

	@Test
	void testUpdateConnectivityStatusRepo_exception() {

		ConnectivityStatusReq req = new ConnectivityStatusReq();
		req.setLoggedInUserId("");

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenThrow(new RuntimeException("DB error"));

		assertThrows(Exception.class, () -> connectivityFormRepo.updateConnectivityStatusRepo(req));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCopyConnectivityFormDetail_success() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();
		req.setFormNo(1L);
		req.setFormId(10L);
		req.setInitiatedBy(1L);

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<FormCopyResponse>>any()))
				.thenAnswer(invocation -> {

					RowMapper<FormCopyResponse> mapper = invocation.getArgument(2);

					ResultSet rs = mock(ResultSet.class);
					when(rs.getLong("tag_id")).thenReturn(100L);
					when(rs.getString("form_name")).thenReturn("FORM_A");

					return Arrays.asList(mapper.mapRow(rs, 0));
				});

		List<FormCopyResponse> result = connectivityFormRepo.copyConnectivityFormDetail(req);

		assertEquals(1, result.size());

	}

	@Test
	void testCopyConnectivityFormDetail_exception() {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<FormCopyResponse>>any()))
				.thenThrow(new RuntimeException("DB error"));

		assertThrows(Exception.class, () -> connectivityFormRepo.copyConnectivityFormDetail(req));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetConnectivityFormRouting_success() throws Exception {

	    when(jdbcTemplate.query(
	            anyString(),
	            anyMap(),
	            ArgumentMatchers.<RowMapper<GetConnectivityApprovalStatusResp>>any()
	    )).thenAnswer(invocation -> {

	        RowMapper<GetConnectivityApprovalStatusResp> mapper =
	                invocation.getArgument(2);

	        ResultSet rs = mock(ResultSet.class);

	        when(rs.getLong("id")).thenReturn(1L);
	        when(rs.getLong("form_no")).thenReturn(10L);
	        when(rs.getLong("route_detail_id")).thenReturn(20L);
	        when(rs.getLong("approver_id")).thenReturn(30L);
	        when(rs.getString("approver_name")).thenReturn("John");
	        when(rs.getInt("rank")).thenReturn(1);
	        when(rs.getString("approval_status")).thenReturn("APPROVED");
	        when(rs.getString("approval_status_abbrev")).thenReturn("AP");
	        when(rs.getLong("form_progress_approver")).thenReturn(2L);
	        when(rs.getLong("form_progress_alternate")).thenReturn(3L);
	        when(rs.getInt("form_progress_status")).thenReturn(1);
	        when(rs.getString("status_updated_on")).thenReturn("2025-01-01");

	        return Arrays.asList(mapper.mapRow(rs, 0));
	    });

	    List<GetConnectivityApprovalStatusResp> result =
	    		connectivityFormRepo.getConnectivityFormRouting(100L);

	    assertEquals(1, result.size());
	    assertEquals(1L, result.get(0).getId());
	}

	@Test
	void testGetConnectivityFormRouting_exception() {

	    when(jdbcTemplate.query(
	            anyString(),
	            anyMap(),
	            ArgumentMatchers.<RowMapper<GetConnectivityApprovalStatusResp>>any()
	    )).thenThrow(new RuntimeException("DB error"));

	    Exception ex = assertThrows(Exception.class,
	            () -> connectivityFormRepo.getConnectivityFormRouting(100L));

	    assertTrue(ex.getMessage().contains("Failed to fetch Connectivity form routing details"));
	}

	@Test
	void testGenerateConnectivityFormPdf_Exception() throws Exception {

		// Arrange
		Long formNo = 1L;

		// Force exception from dependency used inside try block
		when(jdbcTemplate.query(anyString(), anyMap(), ArgumentMatchers.<RowMapper<Object>>any()))
				.thenThrow(new RuntimeException("PDF generation failed"));
		ConnectivityFormRequestParams connectivityFormRequestParams = new ConnectivityFormRequestParams();
		// Act + Assert
		FormApprovalException ex = assertThrows(FormApprovalException.class,
				() -> connectivityFormRepo.getConnectivityFormDetailsRepo(connectivityFormRequestParams));

		assertEquals("PDF_ERROR", ex.getMessage());
		assertEquals("Unable to generate PDF", ex.getMessage());
	}

}