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

import com.form.approval.routing.response.UserDetailsResp;

@SpringBootTest
class OpraEMailRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private OpraEMailRepo opraEMailRepo;

	@BeforeEach
	void setUp() {
		opraEMailRepo = new OpraEMailRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetRegisterEmailDetails() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<UserDetailsResp> rowMapper = (RowMapper<UserDetailsResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("name"))).thenReturn("New");

					List<UserDetailsResp> users = new ArrayList<UserDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		opraEMailRepo.getRegisterEmailDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetRegisterEmailDetailsExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		opraEMailRepo.getRegisterEmailDetails(58L);
	}

}
