package com.form.approval.routing.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.response.IdsKeyValue;

@SpringBootTest
class AppConfigRepoTest {

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplate;

	@MockBean
	private AppConfigRepo appConfigRepo;
	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@BeforeEach
	void setUp() {
		appConfigRepo = new AppConfigRepo(jdbcTemplate, jdbcTemplateTransPortRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetScreenTextDetails() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<IdsKeyValue>>any())).thenAnswer((invocation) -> {

					RowMapper<IdsKeyValue> rowMapper = (RowMapper<IdsKeyValue>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("ScreenTextKey"))).thenReturn("KEY1");
					Mockito.when(rs.getString(ArgumentMatchers.eq("ScreenKeyValue"))).thenReturn("VALUE1");

					List<IdsKeyValue> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		appConfigRepo.getScreenTextDetails(10, 1);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetScreenTextDetailsException() throws SQLException {

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<IdsKeyValue>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		appConfigRepo.getScreenTextDetails(10, 1);
	}
	
	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportScreenTextDetails() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<IdsKeyValue>>any())).thenAnswer((invocation) -> {

					RowMapper<IdsKeyValue> rowMapper = (RowMapper<IdsKeyValue>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("ScreenTextKey"))).thenReturn("KEY1");
					Mockito.when(rs.getString(ArgumentMatchers.eq("ScreenKeyValue"))).thenReturn("VALUE1");

					List<IdsKeyValue> list = new ArrayList<>();
					list.add(rowMapper.mapRow(rs, 0));
					return list;
				});

		appConfigRepo.getTransportScreenTextDetails(10, 1);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportScreenTextDetailsException() throws SQLException {

		Mockito.when(jdbcTemplateTransPortRequest.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<IdsKeyValue>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;
				});

		appConfigRepo.getTransportScreenTextDetails(10, 1);
	}
}