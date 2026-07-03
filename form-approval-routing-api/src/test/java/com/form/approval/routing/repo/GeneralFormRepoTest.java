package com.form.approval.routing.repo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.model.request.UpdateGeneralFormDetailsReq;
import com.form.approval.routing.response.GeneralInfoForm;

@SpringBootTest
class GeneralFormRepoTest {

    @MockBean
    private NamedParameterJdbcTemplate jdbcTemplateActionForm;

    @InjectMocks
    private GeneralFormRepo generalFormRepo;

    @BeforeEach
    void setUp() {
        generalFormRepo = new GeneralFormRepo(null, jdbcTemplateActionForm);
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGeneralInfoFormList_withData() throws SQLException {

        long formNo = 101L;

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                Mockito.<RowMapper<GeneralInfoForm>>any()
        )).thenAnswer(invocation -> {

            RowMapper<GeneralInfoForm> rowMapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getLong("form_no")).thenReturn(101L);
            Mockito.when(rs.getLong("form_id")).thenReturn(1001L);
            Mockito.when(rs.getString("form_title")).thenReturn("Test Form");
            Mockito.when(rs.getString("rationale")).thenReturn("Rationale");
            Mockito.when(rs.getString("recommendation")).thenReturn("Recommendation");
            Mockito.when(rs.getLong("route_id")).thenReturn(1L);
            Mockito.when(rs.getLong("organised_by")).thenReturn(1L);
            Mockito.when(rs.getInt("location_id")).thenReturn(1);
            Mockito.when(rs.getString("resolution_type")).thenReturn("Type A");
            Mockito.when(rs.getString("account_no")).thenReturn("ACC001");
            Mockito.when(rs.getLong("initiated_by")).thenReturn(10L);
            Mockito.when(rs.getString("initiated_by_name")).thenReturn("John Doe");
            Mockito.when(rs.getString("intitiated_on")).thenReturn("2026-01-16");
            Mockito.when(rs.getLong("current_holder")).thenReturn(20L);
            Mockito.when(rs.getString("form_status")).thenReturn("OPEN");
            Mockito.when(rs.getString("fund_status")).thenReturn("FUNDED");
            Mockito.when(rs.getString("resubmitted_status")).thenReturn("NO");
            Mockito.when(rs.getString("updated_on")).thenReturn("2026-01-16");

            List<GeneralInfoForm> list = new ArrayList<>();
            list.add(rowMapper.mapRow(rs, 0));
            return list;
        });

        List<GeneralInfoForm> result = generalFormRepo.generalInfoFormList(formNo);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(Long.valueOf(101L), result.get(0).getFormNo());
        assertEquals("Test Form", result.get(0).getFormTitle());
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGeneralInfoFormList_noData() throws SQLException {
        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                Mockito.any(RowMapper.class)
        )).thenReturn(new ArrayList<>());

        List<GeneralInfoForm> result = generalFormRepo.generalInfoFormList(101L);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGeneralInfoFormList_exception() {
        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                Mockito.any(RowMapper.class)
        )).thenThrow(new DataAccessException("DB error") {
            private static final long serialVersionUID = 1L;
        });

        assertThrows(SQLException.class, () -> generalFormRepo.generalInfoFormList(101L));
    }

    @SuppressWarnings("unchecked")
	@Test
    void testUpdateGeneralFormDetails_success() throws SQLException {
        UpdateGeneralFormDetailsReq req = new UpdateGeneralFormDetailsReq();
        req.setIndicator("U");
        req.setFormNo(101L);
        req.setFormId(1001L);
        req.setFormTitle("Test Form");
        req.setRationale("Rationale");
        req.setRecommendation("Recommendation");
        req.setRouteId(1L);
        req.setOrganisedBy(1L);
        req.setLocationId(1);
        req.setResolutionType("Type A");
        req.setAccountNo("ACC001");
        req.setInitiatedBy(10L);
        req.setFormStatus("OPEN");

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                Mockito.any(RowMapper.class)
        )).thenReturn(Collections.singletonList(123L));

        List<Long> result = generalFormRepo.updateGeneralFormDetails(req);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(123L, result.get(0).longValue());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testUpdateGeneralFormDetails_exception() {
        UpdateGeneralFormDetailsReq req = new UpdateGeneralFormDetailsReq();

        Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class), Mockito.any(RowMapper.class))).thenThrow(new DataAccessException("DB error") {
            private static final long serialVersionUID = 1L;
        });

        assertThrows(SQLException.class, () -> generalFormRepo.updateGeneralFormDetails(req));
    }
}
