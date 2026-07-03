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

import com.form.approval.routing.model.request.EmailPoolReq;
import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.response.GenerateRegistrationResp;

@SpringBootTest
class OpraRegistrationRepoTest {

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplate;

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@InjectMocks
	private OpraRegistrationRepo opraRegistrationRepo;

	@BeforeEach
	void setUp() {
		opraRegistrationRepo = new OpraRegistrationRepo(jdbcTemplate, jdbcTemplateTransPortRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGenerateRegistraionData() throws SQLException {
		GenerateCodeRequest req = new GenerateCodeRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GenerateRegistrationResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GenerateRegistrationResp> rowMapper = (RowMapper<GenerateRegistrationResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_name"))).thenReturn("New");

					List<GenerateRegistrationResp> users = new ArrayList<GenerateRegistrationResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		opraRegistrationRepo.generateRegistraionData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGenerateRegistraionDataExcp() throws SQLException {
		GenerateCodeRequest req = new GenerateCodeRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GenerateRegistrationResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		opraRegistrationRepo.generateRegistraionData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateRegisteredOn() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(59L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		opraRegistrationRepo.updateRegisteredOn(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateRegisteredOnExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		opraRegistrationRepo.updateRegisteredOn(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateEmailPoolData() throws SQLException {
		EmailPoolReq req = new EmailPoolReq();
		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(1);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("v_tag_id"))).thenReturn(56L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		opraRegistrationRepo.updateEmailPoolData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateEmailPoolDataExcp() throws SQLException {
		EmailPoolReq req = new EmailPoolReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		opraRegistrationRepo.updateEmailPoolData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmailPoolData() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<EmailPoolReq>>any())).thenAnswer((invocation) -> {

					RowMapper<EmailPoolReq> rowMapper = (RowMapper<EmailPoolReq>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(56L);

					List<EmailPoolReq> users = new ArrayList<EmailPoolReq>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		opraRegistrationRepo.getEmailPoolData(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetEmailPoolDataExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<EmailPoolReq>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		opraRegistrationRepo.getEmailPoolData(56L);
	}

}
