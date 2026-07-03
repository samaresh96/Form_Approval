package com.form.approval.routing.repo;

import static org.junit.Assert.assertEquals;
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

import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.response.DocumentUpdateResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormSubFolderResp;

@SpringBootTest
class FileUploadRepoTest {
	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	@InjectMocks
	private FileUploadRepo fileUploadRepo;

	@BeforeEach
	void setUp() {
		fileUploadRepo = new FileUploadRepo(jdbcTemplateActionForm, jdbcTemplateActionForm, jdbcTemplateActionForm,
				jdbcTemplateActionForm);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetFormSubfolder() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormSubFolderResp>>any())).thenAnswer((invocation) -> {

					RowMapper<FormSubFolderResp> rowMapper = (RowMapper<FormSubFolderResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("subfolder"))).thenReturn("fghgh");

					List<FormSubFolderResp> users = new ArrayList<FormSubFolderResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		fileUploadRepo.getFormSubfolder(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetFormSubfolderExcp() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FormSubFolderResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.getFormSubfolder(12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateActionFormDocument() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenAnswer((invocation) -> {

					RowMapper<DocumentUpdateResp> rowMapper = (RowMapper<DocumentUpdateResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(0l);

					List<DocumentUpdateResp> users = new ArrayList<DocumentUpdateResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});
		fileUploadRepo.updateActionFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateActionFormDocumentExcp() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.updateActionFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetFileDetails() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<FileDetails> rowMapper = (RowMapper<FileDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(1l);

					List<FileDetails> users = new ArrayList<FileDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		fileUploadRepo.getFileDetails(12, 12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetFileDetailsExcp() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.getFileDetails(12, 12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateBudgetTransferFormDocument() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenAnswer((invocation) -> {

					RowMapper<DocumentUpdateResp> rowMapper = (RowMapper<DocumentUpdateResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(0l);

					List<DocumentUpdateResp> users = new ArrayList<DocumentUpdateResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});
		fileUploadRepo.updateBudgetTransferFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateBudgetTransferFormDocumentExcp() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.updateBudgetTransferFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateTransportationRequestFormDocument() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();

		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenAnswer((invocation) -> {

					RowMapper<DocumentUpdateResp> rowMapper = (RowMapper<DocumentUpdateResp>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("tag_id"))).thenReturn(0l);

					List<DocumentUpdateResp> users = new ArrayList<DocumentUpdateResp>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});
		fileUploadRepo.updateTransportationRequestFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testupdateTransportationRequestFormDocumentExcp() throws SQLException {
		FormDocumentReq formDocReq = new FormDocumentReq();
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<DocumentUpdateResp>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.updateTransportationRequestFormDocument(formDocReq);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBudgetTransferFileDetails() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<FileDetails> rowMapper = (RowMapper<FileDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(1l);

					List<FileDetails> users = new ArrayList<FileDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		fileUploadRepo.getBudgetTransferFileDetails(12, 12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetBudgetTransferFileDetailsExcp() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.getBudgetTransferFileDetails(12, 12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void getTransportRequestFileDetails() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenAnswer((invocation) -> {

					RowMapper<FileDetails> rowMapper = (RowMapper<FileDetails>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong(ArgumentMatchers.eq("form_no"))).thenReturn(1l);

					List<FileDetails> users = new ArrayList<FileDetails>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		fileUploadRepo.getTransportRequestFileDetails(12, 12);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetTransportRequestFileDetailsExcp() throws SQLException {
		Mockito.when(jdbcTemplateActionForm.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<FileDetails>>any())).thenThrow(new DataAccessException(null) {
					private static final long serialVersionUID = 1L;

				});
		fileUploadRepo.getTransportRequestFileDetails(12, 12);
	}

	@Test
	void testDeleteExtraCompDocumentAndData_Exception() throws SQLException {
		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		Mockito.when(jdbcTemplateActionForm.queryForObject(Mockito.anyString(), Mockito.any(Map.class),
				Mockito.eq(String.class))).thenThrow(new DataAccessException("DB error") {
				});

		assertThrows(SQLException.class, () -> {
			fileUploadRepo.deleteExtraCompDocumentAndData(req);
		});
	}

	@Test
	void testDeleteExtraCompDocumentAndData_Success() throws SQLException {
		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		Mockito.when(jdbcTemplateActionForm.queryForObject(Mockito.anyString(), Mockito.any(Map.class),
				Mockito.eq(String.class))).thenReturn("SUCCESS");

		String result = fileUploadRepo.deleteExtraCompDocumentAndData(req);

		assertEquals("SUCCESS", result);
	}

	@Test
	void testDeleteAllDocumentData_Exception() {

		Mockito.when(jdbcTemplateActionForm.queryForObject(Mockito.anyString(), Mockito.any(Map.class),
				Mockito.eq(String.class))).thenThrow(new DataAccessException("DB error") {
				});

		assertThrows(SQLException.class, () -> {
			fileUploadRepo.deleteAllDocumentData(1L, 2);
		});
	}

	@Test
	void testDeleteAllDocumentData_Success() throws SQLException {

		Mockito.when(jdbcTemplateActionForm.queryForObject(Mockito.anyString(), Mockito.any(Map.class),
				Mockito.eq(String.class))).thenReturn("SUCCESS");

		String result = fileUploadRepo.deleteAllDocumentData(1L, 2);

		assertEquals("SUCCESS", result);
	}
}
