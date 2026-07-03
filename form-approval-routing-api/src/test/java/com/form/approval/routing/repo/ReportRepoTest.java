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

import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.response.ActionFormReportResp;
import com.form.approval.routing.response.BudgetTransferRespReportResp;
import com.form.approval.routing.response.ExtraCompReportResp;
import com.form.approval.routing.response.ExtracompReportFormNo;
import com.form.approval.routing.response.ExtracompSummaryReport;
import com.form.approval.routing.response.PersonnelReportResp;

@SpringBootTest
class ReportRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer;

	@InjectMocks
	private ReportRepo reportRepo;

	@BeforeEach
	void setUp() {
		reportRepo = new ReportRepo(jdbcTemplateBudgetTransfer, jdbcTemplateBudgetTransfer);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPersonnelReport() throws SQLException {
		PersonnelReportReq req = new PersonnelReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PersonnelReportResp>>any())).thenAnswer((invocation) -> {

					RowMapper<PersonnelReportResp> rowMapper = (RowMapper<PersonnelReportResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_select_type"))).thenReturn("New");

					List<PersonnelReportResp> users = new ArrayList<PersonnelReportResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getPersonnelReport(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPersonnelReportExcp() throws SQLException {
		PersonnelReportReq req = new PersonnelReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PersonnelReportResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getPersonnelReport(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormReport() throws SQLException {
		ActionFormReportReq actionFormReportReq = new ActionFormReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ActionFormReportResp>>any())).thenAnswer((invocation) -> {

					RowMapper<ActionFormReportResp> rowMapper = (RowMapper<ActionFormReportResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_select_type"))).thenReturn("New");

					List<ActionFormReportResp> users = new ArrayList<ActionFormReportResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getActionFormReport(actionFormReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormReportExcp() throws SQLException {
		ActionFormReportReq actionFormReportReq = new ActionFormReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ActionFormReportResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getActionFormReport(actionFormReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBudgetTransferReport() throws SQLException {
		BudgetTransferReportReq budgetTransferReportReq = new BudgetTransferReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<BudgetTransferRespReportResp>>any())).thenAnswer((invocation) -> {

					RowMapper<BudgetTransferRespReportResp> rowMapper = (RowMapper<BudgetTransferRespReportResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_select_type"))).thenReturn("New");

					List<BudgetTransferRespReportResp> users = new ArrayList<BudgetTransferRespReportResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getBudgetTransferReport(budgetTransferReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompReportReportExcp() throws SQLException {
		BudgetTransferReportReq budgetTransferReportReq = new BudgetTransferReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<BudgetTransferRespReportResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getBudgetTransferReport(budgetTransferReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompReportReport() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtraCompReportResp>>any())).thenAnswer((invocation) -> {

					RowMapper<ExtraCompReportResp> rowMapper = (RowMapper<ExtraCompReportResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("p_select_type"))).thenReturn("New");

					List<ExtraCompReportResp> users = new ArrayList<ExtraCompReportResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getExtraCompReport(extraCompReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompReportExcp() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtraCompReportResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getExtraCompReport(extraCompReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompSummaryReport() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompSummaryReport>>any())).thenAnswer((invocation) -> {

					RowMapper<ExtracompSummaryReport> rowMapper = (RowMapper<ExtracompSummaryReport>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("employeeid"))).thenReturn("New");

					List<ExtracompSummaryReport> users = new ArrayList<ExtracompSummaryReport>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getExtraCompSummaryReport(extraCompReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompSummaryReportExcp() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompSummaryReport>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getExtraCompSummaryReport(extraCompReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompFormNoSummaryReport() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompReportFormNo>>any())).thenAnswer((invocation) -> {

					RowMapper<ExtracompReportFormNo> rowMapper = (RowMapper<ExtracompReportFormNo>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("location_code"))).thenReturn("New");

					List<ExtracompReportFormNo> users = new ArrayList<ExtracompReportFormNo>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		reportRepo.getExtraCompFormNoSummaryReport(extraCompReportReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompFormNoSummaryReportExcp() throws SQLException {
		ExtraCompReportReq extraCompReportReq = new ExtraCompReportReq();
		Mockito.when(jdbcTemplateBudgetTransfer.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompReportFormNo>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		reportRepo.getExtraCompFormNoSummaryReport(extraCompReportReq);
	}

}
