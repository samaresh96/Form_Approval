package com.form.approval.routing.repo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.BudgetTransferDocResp;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetBudgetTransferFormDetailResp;
import com.form.approval.routing.response.GetBudgetTransferFormInfoResp;
import com.form.approval.routing.response.GetBudgetTransferFormResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class BudgetTransferFormRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private BudgetTransferFormRepo budgetTransferFormRepo;

	@Mock
	private Utility utility;

	@BeforeEach
	void setUp() {
		budgetTransferFormRepo = new BudgetTransferFormRepo(jdbcTemplate, jdbcTemplate, null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferForm() throws SQLException {
		GetBudgetTransferFormReq getBudgetTransferFormReq = new GetBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetBudgetTransferFormResp> rowMapper = (RowMapper<GetBudgetTransferFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetBudgetTransferFormResp> users = new ArrayList<GetBudgetTransferFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudgetTransferForm(getBudgetTransferFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormExcp() throws SQLException {
		GetBudgetTransferFormReq getBudgetTransferFormReq = new GetBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudgetTransferForm(getBudgetTransferFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormCount() throws SQLException {
		GetBudgetTransferFormReq getBudgetTransferFormReq = new GetBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_user_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudgetTransferFormCount(getBudgetTransferFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormCountExcp() throws SQLException {
		GetBudgetTransferFormReq getBudgetTransferFormReq = new GetBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudgetTransferFormCount(getBudgetTransferFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormDetail() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormDetailResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetBudgetTransferFormDetailResp> rowMapper = (RowMapper<GetBudgetTransferFormDetailResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetBudgetTransferFormDetailResp> users = new ArrayList<GetBudgetTransferFormDetailResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudgetTransferFormDetail(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormDetailExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormDetailResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudgetTransferFormDetail(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateBudgetTransferForm() throws SQLException, JsonProcessingException {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_indicator"))).thenReturn("I");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.updateBudgetTransferForm(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateBudgetTransferFormExcp() throws SQLException, JsonProcessingException {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.updateBudgetTransferForm(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCopyBudgetTransferFormDetail() throws SQLException, JsonProcessingException {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.copyBudgetTransferFormDetail(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCopyBudgetTransferFormDetailExcp() throws SQLException, JsonProcessingException {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.copyBudgetTransferFormDetail(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testBudgetTransferDocument() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<BudgetTransferDocResp>>any())).thenAnswer((invocation) -> {

					RowMapper<BudgetTransferDocResp> rowMapper = (RowMapper<BudgetTransferDocResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<BudgetTransferDocResp> users = new ArrayList<BudgetTransferDocResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.budgetTransferDocument(54L, 56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testBudgetTransferDocumentExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<BudgetTransferDocResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.budgetTransferDocument(54L, 56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateBudgetTransferStatusRepo() throws SQLException, JsonProcessingException {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.updateBudgetTransferStatusRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateBudgetTransferStatusRepoExcp() throws SQLException, JsonProcessingException {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.updateBudgetTransferStatusRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransAttachReportRepo() throws SQLException, JsonProcessingException {
		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AttachFileResp>>any())).thenAnswer((invocation) -> {

					RowMapper<AttachFileResp> rowMapper = (RowMapper<AttachFileResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("file_name"))).thenReturn(54L);

					List<AttachFileResp> users = new ArrayList<AttachFileResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudetAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransAttachReportRepoExcp() throws SQLException, JsonProcessingException {
		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AttachFileResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudetAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormInfo() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetBudgetTransferFormInfoResp> rowMapper = (RowMapper<GetBudgetTransferFormInfoResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(54L);

					List<GetBudgetTransferFormInfoResp> users = new ArrayList<GetBudgetTransferFormInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudgetTransferFormInfo(45L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormInfoExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetBudgetTransferFormInfoResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudgetTransferFormInfo(45L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormRouting() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetApprovalStatusResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetApprovalStatusResp> rowMapper = (RowMapper<GetApprovalStatusResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetApprovalStatusResp> users = new ArrayList<GetApprovalStatusResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		budgetTransferFormRepo.getBudgetTransferFormRouting(45L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormRoutingExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetApprovalStatusResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		budgetTransferFormRepo.getBudgetTransferFormRouting(45L);
	}

	@Test
	void testGetBulkUserList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.anyMap(),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenAnswer(invocation -> {

					RowMapper<UserResponse> mapper = invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("id")).thenReturn(1L);
					Mockito.when(rs.getString("user_id")).thenReturn("U01");
					Mockito.when(rs.getString("user_name")).thenReturn("Test User");
					Mockito.when(rs.getString("display_value")).thenReturn("Test");
					Mockito.when(rs.getString("user_type")).thenReturn("ADMIN");
					Mockito.when(rs.getString("description")).thenReturn("Desc");

					List<UserResponse> list = new ArrayList<>();
					list.add(mapper.mapRow(rs, 0));

					return list;
				});

		List<UserResponse> result = budgetTransferFormRepo.getBulkUserList("ADMIN", "1,2");

		assertNotNull(result);
		assertEquals(1, result.size());
	}

	@Test
	void testUpdateBudgetTransferFormStatusMultipleRepo_emptyUser() throws SQLException {

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		req.setFormNos("1,2");
		req.setFormId(10L);
		req.setLoggedInUserId(""); // IMPORTANT → triggers IF block
		req.setFundStatus("APPROVED");
		req.setComment("ok");
		req.setIndicator("I");

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenAnswer(invocation -> {

					RowMapper<Long> mapper = invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("ret_val")).thenReturn(99L);

					List<Long> list = new ArrayList<>();
					list.add(mapper.mapRow(rs, 0));
					return list;
				});

		List<Long> result = budgetTransferFormRepo.updateBudgetTransferFormStatusMultipleRepo(req);

		assertNotNull(result);
		assertEquals(1, result.size());
	}

	@Test
	void testUpdateBudgetTransferFormStatusMultipleRepo_exception() {

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		req.setLoggedInUserId("");

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenThrow(new Exception("DB error") {
				});

		assertThrows(SQLException.class, () -> budgetTransferFormRepo.updateBudgetTransferFormStatusMultipleRepo(req));
	}

	@Test
	void testGetBulkUserList_exception() {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.anyMap(),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenThrow(new DataAccessException("DB failure") {
				});

		SQLException ex = assertThrows(SQLException.class,
				() -> budgetTransferFormRepo.getBulkUserList("ADMIN", "1,2"));

		assertNotNull(ex);
	}

	@Test
	void testUpdateBudgetTransferForm_exception() throws Exception {

		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		req.setBudgetTransferList(new ArrayList<>());

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<xml></xml>");

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.anyMap(), ArgumentMatchers.<RowMapper<Long>>any()))
				.thenThrow(new DataAccessException("DB error") {
				});

		assertThrows(SQLException.class, () -> budgetTransferFormRepo.updateBudgetTransferForm(req));
	}
}
