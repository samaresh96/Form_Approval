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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetDriverInfoRequest;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpdateDriverDetailRequest;
import com.form.approval.routing.model.request.UpdateTransportRequestFormReq;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.DashboardCountResp;
import com.form.approval.routing.response.DashboardDataResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetDriverInfoResp;
import com.form.approval.routing.response.GetTransportInfoFormResp;
import com.form.approval.routing.response.GetTransportRequestFormResp;
import com.form.approval.routing.response.PaymentDetailsResponse;
import com.form.approval.routing.response.UpcAssngResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class TransportFormRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@MockBean
	private Utility utility;

	@InjectMocks
	private TransportFormRepo transportFormRepo;

	@BeforeEach
	void setUp() {
		transportFormRepo = new TransportFormRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransPortRequestFormInfoList() throws SQLException {
		GetTransportRequest getTransportRequest = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportRequestFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetTransportRequestFormResp> rowMapper = (RowMapper<GetTransportRequestFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetTransportRequestFormResp> users = new ArrayList<GetTransportRequestFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransPortRequestFormInfoList(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransPortRequestFormInfoListExcp() throws SQLException {
		GetTransportRequest getTransportRequest = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportRequestFormResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransPortRequestFormInfoList(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransportFormCount() throws SQLException {
		GetTransportRequest getTransportRequest = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransportFormCount(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransportFormCountExcp() throws SQLException {
		GetTransportRequest getTransportRequest = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransportFormCount(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateTransportRequestFromDetails() throws SQLException, JsonProcessingException {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.updateTransportRequestFromDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateTransportRequestFromDetailsExcp() throws SQLException, JsonProcessingException {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.updateTransportRequestFromDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDriverInfo() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetDriverInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetDriverInfoResp> rowMapper = (RowMapper<GetDriverInfoResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetDriverInfoResp> users = new ArrayList<GetDriverInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getDriverInfo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDriverInfoExcp() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetDriverInfoResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getDriverInfo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDriverDetailsCount() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("record_count"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getDriverDetailsCount(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDriverDetailsCountExcp() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getDriverDetailsCount(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testcopyTransportFormRepo() throws SQLException, JsonProcessingException {
		CopyTransportFormReq req = new CopyTransportFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.copyTransportFormRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testcopyTransportFormRepoExcp() throws SQLException, JsonProcessingException {
		CopyTransportFormReq req = new CopyTransportFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.copyTransportFormRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateDriverDetails() throws SQLException, JsonProcessingException {
		UpdateDriverDetailRequest req = new UpdateDriverDetailRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.updateDriverDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateDriverDetailsExcp() throws SQLException, JsonProcessingException {
		UpdateDriverDetailRequest req = new UpdateDriverDetailRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.updateDriverDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportRequestPayment() throws SQLException, JsonProcessingException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PaymentDetailsResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<PaymentDetailsResponse> rowMapper = (RowMapper<PaymentDetailsResponse>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("bus_qty"))).thenReturn(54);

					List<PaymentDetailsResponse> users = new ArrayList<PaymentDetailsResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransportRequestPayment(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportRequestPaymentExcp() throws SQLException, JsonProcessingException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PaymentDetailsResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransportRequestPayment(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateTransportFormStatusRepo() throws SQLException, JsonProcessingException {
		TransportStatusReq req = new TransportStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.updateTransportFormStatusRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateBudgetTransferStatusRepoExcp() throws SQLException, JsonProcessingException {
		TransportStatusReq req = new TransportStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.updateTransportFormStatusRepo(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransPortRequestReportInfoList() throws SQLException {
		DownloadPdfReq getTransportRequest = new DownloadPdfReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportInfoFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetTransportInfoFormResp> rowMapper = (RowMapper<GetTransportInfoFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetTransportInfoFormResp> users = new ArrayList<GetTransportInfoFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransPortRequestReportInfoList(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetTransPortRequestReportInfoListExcp() throws SQLException, JsonProcessingException {
		DownloadPdfReq getTransportRequest = new DownloadPdfReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportInfoFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransPortRequestReportInfoList(getTransportRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDashboardDetails() throws SQLException, JsonProcessingException {
		DashboardDetailsReq req = new DashboardDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DashboardDataResp>>any())).thenAnswer((invocation) -> {

					RowMapper<DashboardDataResp> rowMapper = (RowMapper<DashboardDataResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_end_date"))).thenReturn("02.02.02026");

					List<DashboardDataResp> users = new ArrayList<DashboardDataResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getDashboardDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDashboardDetailsExcp() throws SQLException, JsonProcessingException {
		DashboardDetailsReq req = new DashboardDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DashboardDataResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getDashboardDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDashboardCount() throws SQLException, JsonProcessingException {
		DashboardDetailsReq req = new DashboardDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DashboardCountResp>>any())).thenAnswer((invocation) -> {

					RowMapper<DashboardCountResp> rowMapper = (RowMapper<DashboardCountResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_end_date"))).thenReturn("02.02.02026");

					List<DashboardCountResp> users = new ArrayList<DashboardCountResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getDashboardCount(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetDashboardCountExcp() throws SQLException, JsonProcessingException {
		DashboardDetailsReq req = new DashboardDetailsReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DashboardCountResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getDashboardCount(req);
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

		transportFormRepo.getTransAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransAttachReportRepoExcp() throws SQLException, JsonProcessingException {
		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AttachFileResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransPortRequestFormDetails() throws SQLException, JsonProcessingException {
		GetTransportRequest req = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportRequestFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetTransportRequestFormResp> rowMapper = (RowMapper<GetTransportRequestFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt(ArgumentMatchers.eq("p_pagesize"))).thenReturn(54);

					List<GetTransportRequestFormResp> users = new ArrayList<GetTransportRequestFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransPortRequestFormDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransPortRequestFormDetailsExcp() throws SQLException, JsonProcessingException {
		GetTransportRequest req = new GetTransportRequest();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetTransportRequestFormResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransPortRequestFormDetails(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransferDocumentDetails() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<FileDetails> rowMapper = (RowMapper<FileDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<FileDetails> users = new ArrayList<FileDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getTransferDocumentDetails(54L, 56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransferDocumentDetailsExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransferDocumentDetails(54L, 56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportRequestFormRouting() throws SQLException, JsonProcessingException {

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

		transportFormRepo.getTransportRequestFormRouting(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportRequestFormRoutingExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetApprovalStatusResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getTransportRequestFormRouting(54L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testuserLogin() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Map<String, Object>>>any())).thenAnswer((invocation) -> {

					RowMapper<Map<String, Object>> rowMapper = (RowMapper<Map<String, Object>>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<Map<String, Object>> users = new ArrayList<Map<String, Object>>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.userLogin("", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testuserLoginExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Map<String, Object>>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.userLogin("", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetUpcomingAssignmentsList() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpcAssngResp>>any())).thenAnswer((invocation) -> {

					RowMapper<UpcAssngResp> rowMapper = (RowMapper<UpcAssngResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<UpcAssngResp> users = new ArrayList<UpcAssngResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getUpcomingAssignmentsList(0L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetUpcomingAssignmentsListExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpcAssngResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getUpcomingAssignmentsList(0L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBulkUserList() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<UserResponse> rowMapper = (RowMapper<UserResponse>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<UserResponse> users = new ArrayList<UserResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getBulkUserList("", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBulkUserListExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UserResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getBulkUserList("", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetEmailPoolFormRoutingData() throws SQLException, JsonProcessingException {

		TransportStatusReq req = new TransportStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		transportFormRepo.getEmailPoolFormRoutingData(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetEmailPoolFormRoutingDataExcp() throws SQLException, JsonProcessingException {
		TransportStatusReq req = new TransportStatusReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		transportFormRepo.getEmailPoolFormRoutingData(req);
	}

}
