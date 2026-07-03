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

import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.response.GetLocSumryResp;
import com.form.approval.routing.response.GetLocationResp;

@SpringBootTest
class LocationRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private LocationRepo locationRepo;

	@BeforeEach
	void setUp() {
		locationRepo = new LocationRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetLocationResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetLocationResp> rowMapper = (RowMapper<GetLocationResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("location_code"))).thenReturn("New");

					List<GetLocationResp> users = new ArrayList<GetLocationResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		locationRepo.getLocationList(1, null, null, 2, 3);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetBudgetTransferFormExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetLocationResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		locationRepo.getLocationList(1, null, null, 2, 3);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationCount() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("record_count"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		locationRepo.getLocationCount(1, null, null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationCountExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		locationRepo.getLocationCount(1, null, null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateLocation() throws SQLException {
		UpdateLocationReq req = new UpdateLocationReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_location_id"))).thenReturn(54);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		locationRepo.updateLocation(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateLocationExcp() throws SQLException {
		UpdateLocationReq req = new UpdateLocationReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		locationRepo.updateLocation(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationSummry() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetLocSumryResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetLocSumryResp> rowMapper = (RowMapper<GetLocSumryResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("locationid"))).thenReturn(12);

					List<GetLocSumryResp> users = new ArrayList<GetLocSumryResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		locationRepo.getLocationSummry(1);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLocationSummryExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetLocSumryResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		locationRepo.getLocationSummry(1);
	}

}
