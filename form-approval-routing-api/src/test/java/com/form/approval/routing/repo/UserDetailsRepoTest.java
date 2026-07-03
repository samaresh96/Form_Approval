package com.form.approval.routing.repo;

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

import com.form.approval.routing.model.request.GetUserDetailsReq;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.response.EmployeeResp;
import com.form.approval.routing.response.GetUserDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LoginResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateUserReq;
import com.form.approval.routing.response.UserList;
import com.form.approval.routing.response.UserResponse;

@SpringBootTest
class UserDetailsRepoTest {
	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private UserDetailsRepo userDetailsRepo;

	@BeforeEach
	void setUp() {
		userDetailsRepo = new UserDetailsRepo(jdbcTemplate, jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserDetails() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetUserDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetUserDetailsResp> rowMapper = (RowMapper<GetUserDetailsResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("user_id"))).thenReturn("fghgh");

					List<GetUserDetailsResp> users = new ArrayList<GetUserDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getUserDetails(getUserDetails);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserDetailsExcp() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetUserDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getUserDetails(getUserDetails);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testtestGetUserDetailsCount() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("count"))).thenReturn(506l);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getUserDetailsCount(getUserDetails);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testtestGetUserDetailsCountExcp() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getUserDetailsCount(getUserDetails);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateUserDetails() throws SQLException {
		UpdateUserReq updateUserReq = new UpdateUserReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(506l);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.updateUserDetails(updateUserReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateUserDetailsExcp() throws SQLException {
		UpdateUserReq updateUserReq = new UpdateUserReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.updateUserDetails(updateUserReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfo() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<UserResponse> rowMapper = (RowMapper<UserResponse>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("user_name"))).thenReturn("");

					List<UserResponse> users = new ArrayList<UserResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getUserInfo(getUserDetails.getUserType());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfoExcp() throws SQLException {

		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getUserInfo(getUserDetails.getUserType());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLookupValues() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LookupDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<LookupDetails> rowMapper = (RowMapper<LookupDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("lookup_value"))).thenReturn("");

					List<LookupDetails> users = new ArrayList<LookupDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getLookupValues(getUserDetails.getLookupType());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLookupValuesExcp() throws SQLException {
		GetUserDetailsReq getUserDetails = new GetUserDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LoginResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getLookupValues(getUserDetails.getLookupType());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationList() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Locations>>any())).thenAnswer((invocation) -> {

					RowMapper<Locations> rowMapper = (RowMapper<Locations>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("location_name"))).thenReturn("");

					List<Locations> users = new ArrayList<Locations>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getLocationList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationListExcp() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Locations>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getLocationList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmployeeList() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<EmployeeResp>>any())).thenAnswer((invocation) -> {

					RowMapper<EmployeeResp> rowMapper = (RowMapper<EmployeeResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("employee_name"))).thenReturn("");

					List<EmployeeResp> users = new ArrayList<EmployeeResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getEmployeeList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmployeeListExcp() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<EmployeeResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getEmployeeList("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBulkUserListList() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<UserResponse> rowMapper = (RowMapper<UserResponse>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("employee_name"))).thenReturn("");

					List<UserResponse> users = new ArrayList<UserResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getBulkUserList("", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBulkUserListExcp() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<EmployeeResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getBulkUserList("", "");
	}
	
	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfobyId() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserList>>any())).thenAnswer((invocation) -> {

					RowMapper<UserList> rowMapper = (RowMapper<UserList>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("employee_name"))).thenReturn("");

					List<UserList> users = new ArrayList<UserList>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		userDetailsRepo.getUserInfobyId("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfobyIdExcp() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserList>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		userDetailsRepo.getUserInfobyId("");
	}
}
