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
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.response.FormApprovalConfig;

@SpringBootTest
class ConfigRepoTest {

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplate;
	@Mock
	private NamedParameterJdbcTemplate jdbcTemplatetrn;

	@InjectMocks
	private ConfigRepo configRepo;

	@BeforeEach
	void setUp() {
		configRepo = new ConfigRepo(jdbcTemplate, jdbcTemplatetrn);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetMgmtConfigValuesByKey() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormApprovalConfig>>any())).thenAnswer((invocation) -> {

					RowMapper<FormApprovalConfig> rowMapper = (RowMapper<FormApprovalConfig>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("configuration_id"))).thenReturn(256);

					List<FormApprovalConfig> users = new ArrayList<FormApprovalConfig>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		configRepo.getMgmtConfigValuesByKey("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetMgmtConfigValuesByKeyExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormApprovalConfig>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		configRepo.getMgmtConfigValuesByKey("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTrnsptConfigValuesByKey() throws SQLException {
		Mockito.when(jdbcTemplatetrn.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormApprovalConfig>>any())).thenAnswer((invocation) -> {

					RowMapper<FormApprovalConfig> rowMapper = (RowMapper<FormApprovalConfig>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("configuration_key"))).thenReturn("Key");

					List<FormApprovalConfig> users = new ArrayList<FormApprovalConfig>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		configRepo.getTrnsptConfigValuesByKey("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTrnsptConfigValuesByKeyExcp() throws SQLException {
		Mockito.when(jdbcTemplatetrn.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormApprovalConfig>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		configRepo.getTrnsptConfigValuesByKey("");
	}

}
