package com.form.approval.routing.repo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.model.request.UpdateTravelDetailsReq;
import com.form.approval.routing.model.request.UpdateTravelFormReq;
import com.form.approval.routing.response.AFCommentDataResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormData;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.ContractDetail;
import com.form.approval.routing.response.ExtracompDetail;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetContractFormDetailsResp;
import com.form.approval.routing.response.GetPurchasingFormDetailsResp;
import com.form.approval.routing.response.GetPurchasingFormResp;
import com.form.approval.routing.response.GrantDetail;
import com.form.approval.routing.response.PaymentDetail;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.PurchasingDetail;
import com.form.approval.routing.response.TravelDetail;
import com.form.approval.routing.response.TravelFormDetails;
import com.form.approval.routing.response.TravelFormInfoResp;
import com.form.approval.routing.response.UpdateActionFormStatus;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class ActionFormRepoTest {
	@Mock
	private Utility utility;

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private ActionFormRepo actionFormRepo;

	@BeforeEach
	void setUp() {
		actionFormRepo = new ActionFormRepo(jdbcTemplate, jdbcTemplate, null);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPurchasingForm() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetPurchasingFormResp> rowMapper = (RowMapper<GetPurchasingFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(54L);

					List<GetPurchasingFormResp> users = new ArrayList<GetPurchasingFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getPurchasingForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPurchasingFormExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getPurchasingForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPurchasingFormDetails() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetPurchasingFormDetailsResp> rowMapper = (RowMapper<GetPurchasingFormDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<GetPurchasingFormDetailsResp> users = new ArrayList<GetPurchasingFormDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getPurchasingFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetPurchasingFormDetailsExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getPurchasingFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractForm() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetPurchasingFormResp> rowMapper = (RowMapper<GetPurchasingFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<GetPurchasingFormResp> users = new ArrayList<GetPurchasingFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getContractForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractFormExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getContractForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractFormDetails() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetContractFormDetailsResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetContractFormDetailsResp> rowMapper = (RowMapper<GetContractFormDetailsResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<GetContractFormDetailsResp> users = new ArrayList<GetContractFormDetailsResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getContractFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractFormDetailsExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetContractFormDetailsResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getContractFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPersonalFormDetails() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PersonalFormResponse>>any())).thenAnswer((invocation) -> {

					RowMapper<PersonalFormResponse> rowMapper = (RowMapper<PersonalFormResponse>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<PersonalFormResponse> users = new ArrayList<PersonalFormResponse>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getPersonalFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPersonalFormDetailsExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PersonalFormResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getPersonalFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdatePersonalForm() throws SQLException, JsonProcessingException {
		PersonalFormResponse personalFormResponse = new PersonalFormResponse();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_no"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.updatePersonalForm(personalFormResponse);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdatePersonalFormExcp() throws SQLException, JsonProcessingException {
		PersonalFormResponse personalFormResponse = new PersonalFormResponse();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.updatePersonalForm(personalFormResponse);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelForm() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<TravelFormInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<TravelFormInfoResp> rowMapper = (RowMapper<TravelFormInfoResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<TravelFormInfoResp> users = new ArrayList<TravelFormInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getTravelForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelFormExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<PersonalFormResponse>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getTravelForm(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelFormDetails() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<TravelFormDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<TravelFormDetails> rowMapper = (RowMapper<TravelFormDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(54L);

					List<TravelFormDetails> users = new ArrayList<TravelFormDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getTravelFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelFormDetailsExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<TravelFormDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getTravelFormDetails(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateTravelFormDetails() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.updateTravelFormDetails(updateTravelFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateTravelFormDetailsExcp() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.updateTravelFormDetails(updateTravelFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionForm() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getActionForm(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormExcp() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.updateTravelFormDetails(updateTravelFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractFormDetailsByFormNo() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ContractDetail>>any())).thenAnswer((invocation) -> {

					RowMapper<ContractDetail> rowMapper = (RowMapper<ContractDetail>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("company_name"))).thenReturn("This is ");

					List<ContractDetail> users = new ArrayList<ContractDetail>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getContractFormDetailsByFormNo(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetContractFormDetailsByFormNoExcp() throws SQLException, JsonProcessingException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ContractDetail>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getContractFormDetailsByFormNo(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompFormDetails() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompDetail>>any())).thenAnswer((invocation) -> {

					RowMapper<ExtracompDetail> rowMapper = (RowMapper<ExtracompDetail>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("comp_type"))).thenReturn("");

					List<ExtracompDetail> users = new ArrayList<ExtracompDetail>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getExtraCompFormDetails(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetExtraCompFormDetailsExcp() throws SQLException, JsonProcessingException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtracompDetail>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getExtraCompFormDetails(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetGrantFormDetails() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getGrantFormDetails(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetGrantFormDetailsExcp() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getGrantFormDetails(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateActionForm() throws SQLException, JsonProcessingException {
		ActionForm updateTravelFormReq = new ActionForm();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.updateActionForm(updateTravelFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateActionFormExcp() throws SQLException, JsonProcessingException {
		ActionForm updateTravelFormReq = new ActionForm();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.updateActionForm(updateTravelFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelFormDetailsByFormNo() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getTravelFormDetailsByFormNo(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTravelFormDetailsByFormNoExcp() throws SQLException, JsonProcessingException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getTravelFormDetailsByFormNo(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPaymentFormDetailsList() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getPaymentFormDetailsList(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPaymentFormDetailsListExcp() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getPaymentFormDetailsList(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormDetailsRepo() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetPurchasingFormResp> rowMapper = (RowMapper<GetPurchasingFormResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("routing_no"))).thenReturn(54L);

					List<GetPurchasingFormResp> users = new ArrayList<GetPurchasingFormResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getActionFormDetailsRepo(new ActionFormRequestParams());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormDetailsRepoExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetPurchasingFormResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getActionFormDetailsRepo(new ActionFormRequestParams());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCopyActionFormRepo() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.copyActionFormRepo(new CopyActionFormReq());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testCopyActionFormRepoExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.copyActionFormRepo(new CopyActionFormReq());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPurchasingFormList() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		List<UpdateTravelDetailsReq> travelFormDetails = new ArrayList<>();
		travelFormDetails.add(new UpdateTravelDetailsReq());
		updateTravelFormReq.setTravelFormDetails(travelFormDetails);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getPurchasingFormList(12l);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetPurchasingFormListExcp() throws SQLException, JsonProcessingException {
		UpdateTravelFormReq updateTravelFormReq = new UpdateTravelFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getPurchasingFormList(12l);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateActionFormStatusRepo() throws SQLException, JsonProcessingException {
		UpdateActionFormReq updateActionFormReq = new UpdateActionFormReq();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.updateActionFormStatusRepo(updateActionFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateActionFormStatusRepoExcp() throws SQLException, JsonProcessingException {
		UpdateActionFormReq updateActionFormReq = new UpdateActionFormReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.updateActionFormStatusRepo(updateActionFormReq);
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

		actionFormRepo.getAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransAttachReportRepoExcp() throws SQLException, JsonProcessingException {
		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AttachFileResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getAttachReport(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormDetailsRepoCount() throws SQLException, JsonProcessingException {
		ActionFormRequestParams allAttchFileReq = new ActionFormRequestParams();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer((invocation) -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("p_user_id"))).thenReturn(54L);

					List<Long> users = new ArrayList<Long>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getActionFormDetailsRepoCount(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormDetailsRepoCountExcp() throws SQLException, JsonProcessingException {
		ActionFormRequestParams allAttchFileReq = new ActionFormRequestParams();
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getActionFormDetailsRepoCount(allAttchFileReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormRouting() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetApprovalStatusResp>>any())).thenAnswer((invocation) -> {

					RowMapper<GetApprovalStatusResp> rowMapper = (RowMapper<GetApprovalStatusResp>) invocation
							.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(54L);

					List<GetApprovalStatusResp> users = new ArrayList<GetApprovalStatusResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getActionFormRouting(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormRoutingExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetApprovalStatusResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getActionFormRouting(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAFCommentData() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AFCommentDataResp>>any())).thenAnswer((invocation) -> {

					RowMapper<AFCommentDataResp> rowMapper = (RowMapper<AFCommentDataResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("id"))).thenReturn(54L);

					List<AFCommentDataResp> users = new ArrayList<AFCommentDataResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getAFCommentData(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetAFCommentDataExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<AFCommentDataResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getAFCommentData(56L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormReport() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ActionFormData>>any())).thenAnswer((invocation) -> {

					RowMapper<ActionFormData> rowMapper = (RowMapper<ActionFormData>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("last_name"))).thenReturn("");

					List<ActionFormData> users = new ArrayList<ActionFormData>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		actionFormRepo.getActionFormReport("", "", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetActionFormReportExcp() throws SQLException, JsonProcessingException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ActionFormData>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		actionFormRepo.getActionFormReport("", "", "");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateActionFormStatusMultipleRepo() throws SQLException {

		UpdateActionFormReq updateActionFormReq = new UpdateActionFormReq();
		updateActionFormReq.setFormNos("1,2");
		updateActionFormReq.setFormId(12L);
		updateActionFormReq.setLoggedInUserId("");
		updateActionFormReq.setFundStatus("APPROVED");
		updateActionFormReq.setComment("Test");
		updateActionFormReq.setIndicator("Y");

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpdateActionFormStatus>>any())).thenAnswer(invocation -> {

					RowMapper<UpdateActionFormStatus> rowMapper = (RowMapper<UpdateActionFormStatus>) invocation
							.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("ret_val")).thenReturn(1L);
					Mockito.when(rs.getString("ret_result")).thenReturn("SUCCESS");

					List<UpdateActionFormStatus> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));

					return list;
				});

		actionFormRepo.updateActionFormStatusMultipleRepo(updateActionFormReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateActionFormStatusMultipleRepoExcp() throws SQLException {

		UpdateActionFormReq updateActionFormReq = new UpdateActionFormReq();

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpdateActionFormStatus>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		try {
			actionFormRepo.updateActionFormStatusMultipleRepo(updateActionFormReq);
		} catch (SQLException e) {
			// expected
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateExtraCompDetails() throws SQLException {

		String xmlData = "<xml></xml>";

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpdateActionFormStatus>>any())).thenAnswer(invocation -> {

					RowMapper<UpdateActionFormStatus> rowMapper = (RowMapper<UpdateActionFormStatus>) invocation
							.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("_tag_id")).thenReturn(100L);

					List<UpdateActionFormStatus> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));

					return list;
				});

		actionFormRepo.updateExtraCompDetails(xmlData);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateExtraCompDetailsExcp() throws SQLException {

		String xmlData = "<xml></xml>";

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<UpdateActionFormStatus>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		try {
			actionFormRepo.updateExtraCompDetails(xmlData);
		} catch (SQLException e) {
			// expected
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetActionFormDetailsDataTravel() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(3L);

		List<TravelDetail> list = new ArrayList<>();
		list.add((TravelDetail) new Object());

		actionForm.setTravelDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertNotNull(result);
		assertTrue(result.contains("travels"));
		assertTrue(result.contains("travel"));
	}

	@Test
	void testGetActionFormDetailsDataGrant() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(4L);

		List<GrantDetail> list = new ArrayList<>();
		list.add((GrantDetail) new Object());

		actionForm.setGrantDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertTrue(result.contains("GrantDetails"));
		assertTrue(result.contains("GrantDetail"));
	}

	@Test
	void testGetActionFormDetailsDataPurchasing() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(5L);

		List<PurchasingDetail> list = new ArrayList<>();
		list.add((PurchasingDetail) new Object());

		actionForm.setPurchasingDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertTrue(result.contains("purchasingDetail"));
		assertTrue(result.contains("purchasing"));
	}

	@Test
	void testGetActionFormDetailsDataContract() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(6L);

		List<ContractDetail> list = new ArrayList<>();
		list.add((ContractDetail) new Object());

		actionForm.setContarctDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertTrue(result.contains("ContractDetails"));
		assertTrue(result.contains("ContractDetail"));
	}

	@Test
	void testGetActionFormDetailsDataPayment() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(7L);

		List<PaymentDetail> list = new ArrayList<>();
		list.addAll((Collection<? extends PaymentDetail>) new Object());

		actionForm.setPaymentDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertTrue(result.contains("PaymentDetails"));
		assertTrue(result.contains("PaymentDetail"));
	}

	@Test
	void testGetActionFormDetailsDataExtraComp() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(8L);

		List<ExtracompDetail> list = new ArrayList<>();
		list.add((ExtracompDetail) new Object());

		actionForm.setExtraCompDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item></item></ArrayList>");

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertTrue(result.contains("ExtracompDetails"));
		assertTrue(result.contains("ExtracompDetail"));
	}

	@Test
	void testGetActionFormDetailsDataDefault() {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(99L);

		String result = actionFormRepo.getActionFormDetailsData(actionForm);

		assertEquals("", result);
	}

	@Test
	void testGetActionFormDetailsDataException() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormId(3L);

		List<TravelDetail> list = new ArrayList<>();
		list.add((TravelDetail) new Object());

		actionForm.setTravelDetailList(list);

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenThrow(new JsonProcessingException("error") {
			private static final long serialVersionUID = 1L;
		});

		assertThrows(FormApprovalException.class, () -> {
			actionFormRepo.getActionFormDetailsData(actionForm);
		});
	}
}
