package com.form.approval.routing.repo;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.response.DriverList;
import com.form.approval.routing.response.GetQuoteDetailsResp;
import com.form.approval.routing.response.GetQuoteInfoResp;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class QuoteRepoTest {

	@MockBean(name = "dev-jcboetransportrequest-named-param-jdbc-template")
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@MockBean
	private Utility utility;

	@Autowired
	private QuoteRepo quoteRepo;

	@SuppressWarnings("unchecked")
	@Test
	void testGetQuoteDetails() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.any(RowMapper.class))).thenAnswer(invocation -> {

					@SuppressWarnings("unchecked")
					RowMapper<GetQuoteDetailsResp> rowMapper = invocation.getArgument(2, RowMapper.class);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("id")).thenReturn(54L);
					Mockito.when(rs.getString("organisation")).thenReturn("ORG1");
					Mockito.when(rs.getString("pickup_date")).thenReturn("2026-01-25");
					Mockito.when(rs.getString("pickup_time")).thenReturn("08:30");
					Mockito.when(rs.getString("return_date")).thenReturn("2026-01-26");
					Mockito.when(rs.getString("return_time")).thenReturn("18:30");
					Mockito.when(rs.getString("pickup_location")).thenReturn("Location A");
					Mockito.when(rs.getString("destination_location")).thenReturn("Location B");
					Mockito.when(rs.getString("entered_by")).thenReturn("ADMIN");

					List<GetQuoteDetailsResp> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();
		request.setOrganizationId(56L);
		request.setPageSize(10);
		request.setPageNumber(1);

		List<GetQuoteDetailsResp> response = quoteRepo.getQuoteDetails(request);

		Assertions.assertNotNull(response);
		Assertions.assertEquals(1, response.size());
		Assertions.assertEquals(54L, response.get(0).getId());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetQuoteDetailsExcp() {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.any(RowMapper.class))).thenThrow(new DataAccessException("DB Error") {
				});

		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();
		request.setOrganizationId(56L);
		request.setPageSize(10);
		request.setPageNumber(1);

		Assertions.assertThrows(SQLException.class, () -> {
			quoteRepo.getQuoteDetails(request);
		});
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetQuoteCount() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer(invocation -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("record_count")).thenReturn(5L);

					List<Long> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();
		request.setOrganizationId(56L);

		List<Long> response = quoteRepo.getQuoteCount(request);

		Assertions.assertNotNull(response);
		Assertions.assertEquals(1, response.size());
		Assertions.assertEquals(5L, response.get(0));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetQuoteInfo() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetQuoteInfoResp>>any())).thenAnswer(invocation -> {

					RowMapper<GetQuoteInfoResp> rowMapper = (RowMapper<GetQuoteInfoResp>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("quote_id")).thenReturn(101L);
					Mockito.when(rs.getLong("form_no")).thenReturn(10L);
					Mockito.when(rs.getLong("payment_id")).thenReturn(20L);
					Mockito.when(rs.getString("account_no")).thenReturn("ACC1");
					Mockito.when(rs.getLong("organization_id")).thenReturn(1L);
					Mockito.when(rs.getString("organization")).thenReturn("ORG");
					Mockito.when(rs.getString("quote_no")).thenReturn("Q-001");
					Mockito.when(rs.getString("date_time")).thenReturn("2026-01-01");
					Mockito.when(rs.getString("contract_no")).thenReturn("C-01");
					Mockito.when(rs.getString("job_id")).thenReturn("JOB1");
					Mockito.when(rs.getString("first_name")).thenReturn("John");
					Mockito.when(rs.getString("last_name")).thenReturn("Doe");
					Mockito.when(rs.getString("trip_type")).thenReturn("ONEWAY");
					Mockito.when(rs.getString("work_no")).thenReturn("W1");
					Mockito.when(rs.getString("work_email")).thenReturn("a@b.com");
					Mockito.when(rs.getString("pickup_date")).thenReturn("2026-01-25");
					Mockito.when(rs.getString("pickup_time")).thenReturn("08:00");
					Mockito.when(rs.getString("pickup_location")).thenReturn("A");
					Mockito.when(rs.getString("pickup_address")).thenReturn("Addr");
					Mockito.when(rs.getString("pickup_city")).thenReturn("City");
					Mockito.when(rs.getString("pickup_state")).thenReturn("ST");
					Mockito.when(rs.getString("pickup_zip")).thenReturn("12345");
					Mockito.when(rs.getString("return_date")).thenReturn("2026-01-26");
					Mockito.when(rs.getString("return_time")).thenReturn("18:00");
					Mockito.when(rs.getString("destination_location")).thenReturn("B");
					Mockito.when(rs.getString("destination_address")).thenReturn("Addr2");
					Mockito.when(rs.getString("destination_city")).thenReturn("City2");
					Mockito.when(rs.getString("destination_state")).thenReturn("ST2");
					Mockito.when(rs.getInt("bus_qty")).thenReturn(2);
					Mockito.when(rs.getString("bus_type")).thenReturn("AC");
					Mockito.when(rs.getDouble("hours")).thenReturn(5.0);
					Mockito.when(rs.getDouble("cost")).thenReturn(100.0);
					Mockito.when(rs.getDouble("total")).thenReturn(200.0);
					Mockito.when(rs.getString("entered_by")).thenReturn("ADMIN");
					Mockito.when(rs.getString("viewing")).thenReturn("Y");

					List<GetQuoteInfoResp> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		List<GetQuoteInfoResp> response = quoteRepo.getQuoteInfo(101L);

		Assertions.assertNotNull(response);
		Assertions.assertEquals(1, response.size());
		Assertions.assertEquals(101L, response.get(0).getQuoteId());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetDriverList() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DriverList>>any())).thenAnswer(invocation -> {

					RowMapper<DriverList> rowMapper = (RowMapper<DriverList>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("id")).thenReturn(1L);
					Mockito.when(rs.getLong("driver_id")).thenReturn(100L);
					Mockito.when(rs.getString("driver_name")).thenReturn("Driver One");

					List<DriverList> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		List<DriverList> response = quoteRepo.getDriverList(0);

		Assertions.assertNotNull(response);
		Assertions.assertEquals(1, response.size());
		Assertions.assertEquals("Driver One", response.get(0).getDriverName());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateQuoteDetailsSuccess() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.any(ResultSetExtractor.class))).thenAnswer(invocation -> {

					ResultSetExtractor<?> extractor = invocation.getArgument(0, ResultSetExtractor.class);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.next()).thenReturn(true).thenReturn(false);
					Mockito.when(rs.getLong("payment_tag_id")).thenReturn(101L);
					Mockito.when(rs.getLong("quote_tag_id")).thenReturn(202L);

					return extractor.extractData(rs);
				});

		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();
		req.setFormNo(1L);
		req.setOrganisation(10);
		req.setWorkNo("WORK-1");
		req.setWorkEmail("test@test.com");
		req.setPickupDt("2026-01-25");
		req.setPickupTime("08:00");
		req.setPickupLocation(1);
		req.setPickupAddr("Address A");
		req.setPickupCity("City A");
		req.setPickupState("ST");
		req.setPickupZip("12345");
		req.setDestLocation("Location B");
		req.setDestAddr("Address B");
		req.setDestCity("City B");
		req.setDestState("ST2");
		req.setReturnDt("2026-01-26");
		req.setReturnTime("18:00");
		req.setUserId(99L);

		req.setPaymentIndicator("I");
		req.setPaymentId(1L);
		req.setBusQty(2);
		req.setBusType("AC");
		req.setNoOfHour(BigDecimal.valueOf(5.0));
		req.setCostRate(BigDecimal.valueOf(100.0));
		req.setTotalAmt(BigDecimal.valueOf(500.0));
		req.setTotalPay(BigDecimal.valueOf(500.0));

		req.setQuoteIndicator("I");
		req.setQuoteId(10L);
		req.setDriverId("50L");

		List<Long> response = quoteRepo.updateQuoteDetails(req);

		Assertions.assertNotNull(response);
		Assertions.assertEquals(0, response.size());
	}
}
