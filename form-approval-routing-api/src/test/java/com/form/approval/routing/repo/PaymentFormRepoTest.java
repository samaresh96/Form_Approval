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
import com.form.approval.routing.model.request.UpdatePaymentFormDetailsReq;
import com.form.approval.routing.response.GetPaymentFormDetailsResp;
import com.form.approval.routing.response.PaymentFormInfoResp;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
public class PaymentFormRepoTest {

    @MockBean
    private NamedParameterJdbcTemplate jdbcTemplateActionForm;

    @MockBean
    private Utility utility;

    @InjectMocks
    private PaymentFormRepo paymentFormRepo;

    @BeforeEach
    void setUp() {
        paymentFormRepo =
                new PaymentFormRepo(null, jdbcTemplateActionForm, utility);
    }


    @SuppressWarnings("unchecked")
    @Test
    void testGetPaymentFormInfoList() throws SQLException {

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<PaymentFormInfoResp>>any()))
            .thenReturn(new ArrayList<>());

        paymentFormRepo.getPaymentFormInfoList(1L);

        Mockito.verify(jdbcTemplateActionForm, Mockito.times(1))
            .query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<PaymentFormInfoResp>>any()
            );
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGetPaymentFormInfoListExcp() throws SQLException {

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<PaymentFormInfoResp>>any()))
            .thenThrow(new DataAccessException(null) {
                private static final long serialVersionUID = 1L;
            });

        Assertions.assertThrows(SQLException.class, () ->
            paymentFormRepo.getPaymentFormInfoList(1L)
        );
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGetPaymentFormDetailsList() throws SQLException {

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<GetPaymentFormDetailsResp>>any()))
            .thenAnswer(invocation -> {

                RowMapper<GetPaymentFormDetailsResp> rowMapper =
                        (RowMapper<GetPaymentFormDetailsResp>) invocation.getArgument(2);

                ResultSet rs = Mockito.mock(ResultSet.class);

                Mockito.when(rs.getLong("id")).thenReturn(1L);
                Mockito.when(rs.getInt("fiscal_year")).thenReturn(2025);

                List<GetPaymentFormDetailsResp> list = new ArrayList<>();
                list.add(rowMapper.mapRow(rs, 0));
                return list;
            });

        paymentFormRepo.getPaymentFormDetailsList(1L);
    }

    @SuppressWarnings("unchecked")
    @Test
    void testGetPaymentFormDetailsListExcp() throws SQLException {

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<GetPaymentFormDetailsResp>>any()))
            .thenThrow(new DataAccessException(null) {
                private static final long serialVersionUID = 1L;
            });

        Assertions.assertThrows(SQLException.class, () ->
            paymentFormRepo.getPaymentFormDetailsList(1L)
        );
    }


    @SuppressWarnings("unchecked")
    @Test
    void testUpdatePaymentForm() throws SQLException, JsonProcessingException {

        UpdatePaymentFormDetailsReq req = new UpdatePaymentFormDetailsReq();

        Mockito.when(utility.stringToXmlFormat(Mockito.any()))
                .thenReturn("<xml></xml>");

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<Long>>any()))
            .thenAnswer(invocation -> {

                RowMapper<Long> rowMapper =
                        (RowMapper<Long>) invocation.getArgument(2);

                ResultSet rs = Mockito.mock(ResultSet.class);
                Mockito.when(rs.getLong("tag_id")).thenReturn(1L);

                List<Long> list = new ArrayList<>();
                list.add(rowMapper.mapRow(rs, 0));
                return list;
            });

        paymentFormRepo.updatePaymentForm(req);
    }

    @SuppressWarnings("unchecked")
    @Test
    void testUpdatePaymentFormExcp()
            throws SQLException, JsonProcessingException {

        UpdatePaymentFormDetailsReq req = new UpdatePaymentFormDetailsReq();

        Mockito.when(utility.stringToXmlFormat(Mockito.any()))
                .thenReturn("<xml></xml>");

        Mockito.when(jdbcTemplateActionForm.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<Long>>any()))
            .thenThrow(new DataAccessException(null) {
                private static final long serialVersionUID = 1L;
            });

        Assertions.assertThrows(SQLException.class, () ->
            paymentFormRepo.updatePaymentForm(req)
        );
    }
}
