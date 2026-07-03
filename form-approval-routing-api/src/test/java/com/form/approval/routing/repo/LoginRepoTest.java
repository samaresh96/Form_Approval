package com.form.approval.routing.repo;

import static org.mockito.ArgumentMatchers.anyString;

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

import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.response.LoginResp;
import com.form.approval.routing.response.MenuResp;

@SpringBootTest
class LoginRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private LoginRepo loginRepo;

	@BeforeEach
	void setUp() {
		loginRepo = new LoginRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCheckLoginData() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LoginResp>>any())).thenAnswer((invocation) -> {

					RowMapper<LoginResp> rowMapper = (RowMapper<LoginResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("result_code"))).thenReturn(506);

					List<LoginResp> users = new ArrayList<LoginResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		loginRepo.checkLoginData(loginData);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCheckLoginDataExcp() throws SQLException {
		LogInReq loginData = new LogInReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LoginResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		loginRepo.checkLoginData(loginData);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testmenuListByUserType() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<MenuResp>>any())).thenAnswer((invocation) -> {

					RowMapper<MenuResp> rowMapper = (RowMapper<MenuResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("navigation_path"))).thenReturn("");

					List<MenuResp> users = new ArrayList<MenuResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		loginRepo.menuListByUserType("", 0,anyString());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testmenuListByUserTypeExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<MenuResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		loginRepo.menuListByUserType("", 0,anyString());
	}
}
