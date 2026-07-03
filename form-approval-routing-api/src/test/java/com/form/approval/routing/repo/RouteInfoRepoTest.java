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

import com.form.approval.routing.model.request.GetAllRouteReq;
import com.form.approval.routing.model.request.GetRouteInfoReq;
import com.form.approval.routing.model.request.ReplaceRouteApprvrDetailsReq;
import com.form.approval.routing.model.request.UpdateUserRouteReq;
import com.form.approval.routing.response.AllRouteListResp;
import com.form.approval.routing.response.ApprvRouteListResp;
import com.form.approval.routing.response.GetRouteInfoResp;
import com.form.approval.routing.response.GetUserRouteResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.RouteAprvResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteDetailListResp;
import com.form.approval.routing.response.UserRouteListResp;
import com.form.approval.routing.response.UserRouteListResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class RouteInfoRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@MockBean
	private Utility utility;

	@InjectMocks
	private RouteInfoRepo routeInfoRepo;

	@BeforeEach
	void setUp() {
		routeInfoRepo = new RouteInfoRepo(jdbcTemplate, utility);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetApproverRouteDetails() throws SQLException {
		GetRouteInfoReq getRouteInfoReq = new GetRouteInfoReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetRouteInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetRouteInfoResp> rowMapper = (RowMapper<GetRouteInfoResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_user_id"))).thenReturn("fghgh");

					List<GetRouteInfoResp> users = new ArrayList<GetRouteInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getApproverRouteDetails(getRouteInfoReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetApproverRouteDetailsExcp() throws SQLException {
		GetRouteInfoReq getRouteInfoReq = new GetRouteInfoReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetRouteInfoResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getApproverRouteDetails(getRouteInfoReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetRouteInfoCount() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("count"))).thenReturn(506l);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getRouteInfoCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetRouteInfoCountExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getRouteInfoCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void tesTreplaceRouteApproverDetails() throws SQLException {
		ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq = new ReplaceRouteApprvrDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(506l);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.replaceRouteApproverDetails(replaceRouteApprvrDetailsReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testTreplaceRouteApproverDetailsExcp() throws SQLException {
		ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq = new ReplaceRouteApprvrDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.replaceRouteApproverDetails(replaceRouteApprvrDetailsReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLookupValues() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LookupDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("lookup_type"))).thenReturn("ADMIN");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getLookupValues("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetLookupValuesExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<LookupDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getLookupValues("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfo() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(50L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserInfo("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserInfoExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteInfo("NEW", "NEW");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteInfo() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("route_name"))).thenReturn("name");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteInfo("NEW", "NEW");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteInfoExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserInfo("");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResp>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(59L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteList(50L, false);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteList(50L, false);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetUserRouteInfoList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<UserRouteListResponse> rowMapper = (RowMapper<UserRouteListResponse>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("route_id"))).thenReturn(59L);

					List<UserRouteListResponse> users = new ArrayList<UserRouteListResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteList(50L, false);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetUserRouteInfoListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteList(50L, false);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteDetailList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteDetailListResp>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(59L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteDetailList(50L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteDetailListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteDetailListResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteDetailList(50L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGgetApprvRouteList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ApprvRouteListResp>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("approver"))).thenReturn("Apprv");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteDetailList(50L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetApprvRouteListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ApprvRouteListResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteDetailList(50L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteDetails() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetUserRouteResp>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_user_id"))).thenReturn("Apprv");

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteDetails(new GetRouteInfoReq());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteDetailsExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetUserRouteResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteDetails(new GetRouteInfoReq());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteCount() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("count"))).thenReturn(55L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserRouteCountExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteCount("", null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateRoute() throws SQLException {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_route_id"))).thenReturn(55L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.updateRoute(updateUserRouteReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateRouteExcp() throws SQLException {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.updateRoute(updateUserRouteReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateUserRoute() throws SQLException {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_user_id"))).thenReturn(55L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.updateUserRoute(updateUserRouteReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateUserRouteExcp() throws SQLException {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.updateUserRoute(updateUserRouteReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void getUserRouteInfoList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<UserRouteListResponse> rowMapper = (RowMapper<UserRouteListResponse>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("route_id"))).thenReturn(55L);

					List<UserRouteListResponse> users = new ArrayList<UserRouteListResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getUserRouteInfoList("New");
	}

	@SuppressWarnings("unchecked")
	@Test
	void getUserRouteInfoListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserRouteListResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getUserRouteInfoList("New");
	}

	@SuppressWarnings("unchecked")
	@Test
	void getApprvRouteList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ApprvRouteListResp>>any())).thenAnswer((invocation) -> {

					RowMapper<ApprvRouteListResp> rowMapper = (RowMapper<ApprvRouteListResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("route_id"))).thenReturn(55L);

					List<ApprvRouteListResp> users = new ArrayList<ApprvRouteListResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getApprvRouteList();
	}

	@SuppressWarnings("unchecked")
	@Test
	void getApprvRouteListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ApprvRouteListResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getApprvRouteList();
	}

	@Test
	void testGetAllRouteList() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();
		req.setRouteName("Route1");
		req.setRouteType("TYPE1");
		req.setPageSize(10);
		req.setPageNumber(1);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AllRouteListResp>>any())).thenAnswer(invocation -> {

					RowMapper<AllRouteListResp> rowMapper = (RowMapper<AllRouteListResp>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("sl_no")).thenReturn(1L);
					Mockito.when(rs.getLong("route_id")).thenReturn(101L);
					Mockito.when(rs.getString("route_name")).thenReturn("Route1");
					Mockito.when(rs.getString("route_type")).thenReturn("TYPE1");
					Mockito.when(rs.getLong("approver_count")).thenReturn(5L);

					List<AllRouteListResp> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		List<AllRouteListResp> response = routeInfoRepo.getAllRouteList(req);

		assertNotNull(response);
		assertEquals(1, response.size());
		assertEquals("Route1", response.get(0).getRouteName());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAllRouteList_Exception() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AllRouteListResp>>any())).thenThrow(new DataAccessException("DB Error") {
					private static final long serialVersionUID = 1L;
				});

		assertThrows(SQLException.class, () -> {
			routeInfoRepo.getAllRouteList(req);
		});
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAllRouteListCount() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();
		req.setRouteName("Route1");
		req.setRouteType("TYPE1");

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer(invocation -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("count")).thenReturn(10L);

					List<Long> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		List<Long> response = routeInfoRepo.getAllRouteListCount(req);

		assertNotNull(response);
		assertEquals(1, response.size());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAllRouteListCount_Exception() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException("DB Error") {
					private static final long serialVersionUID = 1L;
				});

		assertThrows(SQLException.class, () -> {
			routeInfoRepo.getAllRouteListCount(req);
		});
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetRouteAprvDetailList() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<RouteAprvResp>>any())).thenAnswer((invocation) -> {

					RowMapper<RouteAprvResp> rowMapper = (RowMapper<RouteAprvResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(59L);

					List<RouteAprvResp> users = new ArrayList<RouteAprvResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		routeInfoRepo.getRouteAprvDetailList(50L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetRouteAprvDetailListExcp() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<RouteAprvResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		routeInfoRepo.getRouteAprvDetailList(50L);
	}

}
