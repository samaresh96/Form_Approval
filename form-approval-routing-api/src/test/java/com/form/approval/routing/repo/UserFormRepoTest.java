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
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.response.AssignInfoForm;
import com.form.approval.routing.response.FormVsUserResp;
import com.form.approval.routing.response.UserFormInfoResp;

@SpringBootTest
class UserFormRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private UserFormRepo userFormRepo;

	@BeforeEach
	void setUp() {
		userFormRepo = new UserFormRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetFormInfoList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserFormInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<UserFormInfoResp> rowMapper = (RowMapper<UserFormInfoResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("form_abbreviation"))).thenReturn("fghgh");

					List<UserFormInfoResp> users = new ArrayList<UserFormInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userFormRepo.getFormInfoList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserDetailsExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserFormInfoResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userFormRepo.getFormInfoList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testAssignInfoFormList() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AssignInfoForm>>any())).thenAnswer((invocation) -> {

					RowMapper<AssignInfoForm> rowMapper = (RowMapper<AssignInfoForm>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_user_id"))).thenReturn("fghgh");

					List<AssignInfoForm> users = new ArrayList<AssignInfoForm>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userFormRepo.assignInfoFormList(0, "", null, 0, 0);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testAssignInfoFormListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AssignInfoForm>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userFormRepo.assignInfoFormList(0, "", null, 0, 0);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testassignInfoFormListCount() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_user_id"))).thenReturn("fghgh");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userFormRepo.assignInfoFormListCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testassignInfoFormListCountExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userFormRepo.assignInfoFormListCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateuserFormDetails() throws SQLException {
		UpdateUserFormDetailsReq updateReq = new UpdateUserFormDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_user_id"))).thenReturn("fghgh");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userFormRepo.updateuserFormDetails(updateReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateuserFormDetailsExcp() throws SQLException {
		UpdateUserFormDetailsReq updateReq = new UpdateUserFormDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userFormRepo.updateuserFormDetails(updateReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetFormVsUserList() throws SQLException {
		String formType = "TEST";

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormVsUserResp>>any())).thenAnswer(invocation -> {

					RowMapper<FormVsUserResp> rowMapper = (RowMapper<FormVsUserResp>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("id")).thenReturn(1L);
					Mockito.when(rs.getString("user_id")).thenReturn("user1");
					Mockito.when(rs.getLong("employee_id")).thenReturn(1001L);
					Mockito.when(rs.getString("name")).thenReturn("Test User");
					Mockito.when(rs.getString("email_id")).thenReturn("test@mail.com");
					Mockito.when(rs.getInt("location_id")).thenReturn(10);
					Mockito.when(rs.getString("user_type")).thenReturn("ADMIN");
					Mockito.when(rs.getLong("alternate_approver_id")).thenReturn(2001L);
					Mockito.when(rs.getString("description")).thenReturn("desc");
					Mockito.when(rs.getBoolean("is_privilege")).thenReturn(true);
					Mockito.when(rs.getBoolean("is_routed_action_form")).thenReturn(true);
					Mockito.when(rs.getBoolean("is_generate_report")).thenReturn(false);
					Mockito.when(rs.getBoolean("is_budget_transfer")).thenReturn(false);
					Mockito.when(rs.getBoolean("is_received_email")).thenReturn(true);
					Mockito.when(rs.getBoolean("is_active")).thenReturn(true);

					List<FormVsUserResp> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		List<FormVsUserResp> response = userFormRepo.getFormVsUserList(formType);

		assertNotNull(response);
		assertEquals(1, response.size());
		assertEquals("user1", response.get(0).getUserId());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetFormVsUserList_Exception() throws SQLException {
		String formType = "TEST";

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormVsUserResp>>any())).thenThrow(new DataAccessException("DB Error") {
					private static final long serialVersionUID = 1L;
				});

		assertThrows(SQLException.class, () -> {
			userFormRepo.getFormVsUserList(formType);
		});
	}

}
