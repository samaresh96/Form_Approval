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

import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.response.GetContractDetailsResp;

@SpringBootTest
class ContractRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private ContractRepo contractRepo;

	@BeforeEach
	void setUp() {
		contractRepo = new ContractRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetContractDetails() throws SQLException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetContractDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetContractDetailsResp> rowMapper = (RowMapper<GetContractDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetContractDetailsResp> users = new ArrayList<GetContractDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		contractRepo.getContractDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormExcp() throws SQLException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetContractDetailsResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		contractRepo.getContractDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetContractCount() throws SQLException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		contractRepo.getContractCount(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetContractCountExcp() throws SQLException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		contractRepo.getContractCount(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetCancelContractData() throws SQLException {
		GetCancelContractReq req = new GetCancelContractReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_user_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		contractRepo.getCancelContractData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetCancelContractDataExcp() throws SQLException {
		GetCancelContractReq req = new GetCancelContractReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		contractRepo.getCancelContractData(req);
	}

}
