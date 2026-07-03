package com.form.approval.routing.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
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
import com.form.approval.routing.model.request.UpdateExtraCompFormDetailsReq;
import com.form.approval.routing.response.ExtraCompInfoResp;
import com.form.approval.routing.response.GetExtraCompFormDetailsResp;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
public class ExtraCompFormRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	@MockBean
	private Utility utility;

	@InjectMocks
	private ExtraCompFormRepo extraCompFormRepo;

	@BeforeEach
	void setUp() {
		extraCompFormRepo = new ExtraCompFormRepo(null, jdbcTemplateActionForm, utility);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetExtraCompFormInfoList() throws SQLException {

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtraCompInfoResp>>any())).thenReturn(new ArrayList<>());

		extraCompFormRepo.getExtraCompFormInfoList(1L);

		Mockito.verify(jdbcTemplateActionForm, Mockito.times(1)).query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtraCompInfoResp>>any());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetExtraCompFormInfoListExcp() throws SQLException {

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<ExtraCompInfoResp>>any())).thenAnswer((invocation) -> {

					RowMapper<ExtraCompInfoResp> rowMapper = (RowMapper<ExtraCompInfoResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(54L);

					List<ExtraCompInfoResp> users = new ArrayList<ExtraCompInfoResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});
		extraCompFormRepo.getExtraCompFormInfoList(1L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetExtraCompFormDetails() throws SQLException {

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetExtraCompFormDetailsResp>>any())).thenAnswer(invocation -> {

					RowMapper<GetExtraCompFormDetailsResp> rowMapper = (RowMapper<GetExtraCompFormDetailsResp>) invocation
							.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("id")).thenReturn(1L);
					Mockito.when(rs.getInt("fiscal_year")).thenReturn(2025);
					Mockito.when(rs.getString("grant_description")).thenReturn("DESC");
					Mockito.when(rs.getString("contact_period")).thenReturn("PERIOD");
					Mockito.when(rs.getBigDecimal("grant_amount")).thenReturn(java.math.BigDecimal.ONE);
					Mockito.when(rs.getString("receiving_dept")).thenReturn("DEPT");
					Mockito.when(rs.getString("account_no")).thenReturn("ACC");

					List<GetExtraCompFormDetailsResp> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		extraCompFormRepo.getExtraCompFormDetails(1L);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetGrantFormDetailsExcp() throws SQLException {

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<GetExtraCompFormDetailsResp>>any()))
				.thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		Assertions.assertThrows(SQLException.class, () -> extraCompFormRepo.getExtraCompFormDetails(1L));
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateExtraCompForm() throws SQLException, JsonProcessingException {

		UpdateExtraCompFormDetailsReq req = new UpdateExtraCompFormDetailsReq();

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item/></ArrayList>");

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenAnswer(invocation -> {

					RowMapper<Long> rowMapper = (RowMapper<Long>) invocation.getArgument(2);

					ResultSet rs = Mockito.mock(ResultSet.class);
					Mockito.when(rs.getLong("tag_id")).thenReturn(10L);

					List<Long> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		extraCompFormRepo.updateExtraCompDetailsForm(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testUpdateExtraCompFormExcp() throws JsonProcessingException, SQLException {

		UpdateExtraCompFormDetailsReq req = new UpdateExtraCompFormDetailsReq();

		Mockito.when(utility.stringToXmlFormat(Mockito.any())).thenReturn("<ArrayList><item/></ArrayList>");

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Long>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		Assertions.assertThrows(SQLException.class, () -> extraCompFormRepo.updateExtraCompDetailsForm(req));
	}
}
