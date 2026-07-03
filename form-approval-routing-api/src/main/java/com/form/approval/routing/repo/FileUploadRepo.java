/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.repo;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.response.DocumentUpdateResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class FileUploadRepo {
	private final Logger logger = LogManager.getLogger(FileUploadRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;
	private NamedParameterJdbcTemplate jdbcTemplate;
	private NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer;
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public FileUploadRepo(NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm,
			@Qualifier("dev-jcboebudgettransfer-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer,
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplate = jdbcTemplate;
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
		this.jdbcTemplateBudgetTransfer = jdbcTemplateBudgetTransfer;
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	public List<FormSubFolderResp> getFormSubfolder(long formTypeId) throws SQLException {
		logger.debug("Calling db function fn_get_form_subfolder with parameter(s): -{}", formTypeId);

		final String query = "SELECT * FROM fn_get_form_subfolder(:p_forminfo_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_forminfo_id", formTypeId);

		try {
			List<FormSubFolderResp> formSubFolder = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new FormSubFolderResp(rs.getLong("forminfo_id"),

							rs.getString("subfolder"),

							rs.getString("description")));

			logger.debug("Record fetched successfully. Total records: {}", formSubFolder.size());

			return formSubFolder;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_form_subfolder: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DocumentUpdateResp> updateActionFormDocument(FormDocumentReq formDocReq) throws SQLException {
		logger.debug("Calling db function fn_update_action_form_document with parameter(s): -{}", formDocReq);

		final String query = "SELECT * FROM fn_update_action_form_document(:p_indicator,:p_id,:p_form_no,:p_document_type,:p_form_id,:p_original_file_name,:p_original_file_extn,:p_original_file_size,:p_encrypted_file_guid,:p_file_storage_ind,:p_uploaded_by)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", formDocReq.getIndicator());
		params.put("p_id", formDocReq.getId());
		params.put("p_form_no", formDocReq.getFormNo());
		params.put("p_document_type", formDocReq.getDocumentType());
		params.put("p_form_id", formDocReq.getFormId());
		params.put("p_original_file_name", formDocReq.getOriginalFileName());
		params.put("p_original_file_extn", formDocReq.getOriginalFileExtn());

		if (StringUtils.isNotEmpty(formDocReq.getOriginalFileSize())) {
			params.put("p_original_file_size", new BigDecimal(String.valueOf(formDocReq.getOriginalFileSize())));
		} else {
			params.put("p_original_file_size", 0);
		}

		params.put("p_encrypted_file_guid", StringUtils.replace(formDocReq.getEncryptedFileGuid(), ".txt", ""));
		params.put("p_file_storage_ind", formDocReq.getFileStorageInd());

		if (StringUtils.isNotEmpty(formDocReq.getLoggedInUser())) {
			params.put("p_uploaded_by", AES.decrypt(formDocReq.getLoggedInUser(), Constant.SALT_AES));
		} else {
			params.put("p_uploaded_by", 0);
		}

		try {
			List<DocumentUpdateResp> updatedList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new DocumentUpdateResp(rs.getLong("tag_id"), rs.getString("updated_on")));

			logger.debug("Record updated successfully...");

			return updatedList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_update_action_form_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FileDetails> getFileDetails(long id, long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_action_form_document with parameter(s): -{}", "");

		final String query = "SELECT * FROM fn_get_action_form_document(:p_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", id);
		params.put("p_form_no", formNo);

		try {

			List<FileDetails> documentList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new FileDetails(rs.getLong("id"), rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getInt("document_type"), rs.getString("original_file_name"),
							rs.getString("original_file_extn"), rs.getDouble("original_file_size"),
							rs.getString("encrypted_file_guid"), rs.getString("file_storage_ind"),
							rs.getString("uploaded_on"), rs.getLong("uploaded_by"), rs.getString("uploaded_by_name"),
							rs.getString("subfolder")));

			logger.debug("Record fetched successfully. Total records: {}", documentList.size());

			return documentList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_get_action_form_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DocumentUpdateResp> updateBudgetTransferFormDocument(FormDocumentReq formDocReq) throws SQLException {
		logger.debug("Calling db function fn_update_budget_transfer_document with parameter(s): -{}", formDocReq);

		final String query = "SELECT * FROM fn_update_budget_transfer_document(:p_indicator,:p_id,:p_form_no,:p_document_type,:p_original_file_name,:p_original_file_extn,:p_original_file_size,:p_encrypted_file_guid,:p_file_storage_ind,:p_uploaded_by)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", formDocReq.getIndicator());
		params.put("p_id", formDocReq.getId());
		params.put("p_form_no", formDocReq.getFormNo());
		params.put("p_document_type", formDocReq.getDocumentType());
		params.put("p_original_file_name", formDocReq.getOriginalFileName());
		params.put("p_original_file_extn", formDocReq.getOriginalFileExtn());

		if (StringUtils.isNotEmpty(formDocReq.getOriginalFileSize())) {
			params.put("p_original_file_size", new BigDecimal(String.valueOf(formDocReq.getOriginalFileSize())));
		} else {
			params.put("p_original_file_size", 0);
		}

		params.put("p_encrypted_file_guid", StringUtils.replace(formDocReq.getEncryptedFileGuid(), ".txt", ""));
		params.put("p_file_storage_ind", formDocReq.getFileStorageInd());

		if (StringUtils.isNotEmpty(formDocReq.getLoggedInUser())) {
			params.put("p_uploaded_by", AES.decrypt(formDocReq.getLoggedInUser(), Constant.SALT_AES));
		} else {
			params.put("p_uploaded_by", 0);
		}

		try {
			List<DocumentUpdateResp> updatedList = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new DocumentUpdateResp(rs.getLong("tag_id"), rs.getString("updated_on")));

			logger.debug("Record updated successfully...");

			return updatedList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_update_budget_transfer_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DocumentUpdateResp> updateTransportationRequestFormDocument(FormDocumentReq formDocReq)
			throws SQLException {
		logger.debug("Calling db function fn_update_transport_request_document with parameter(s): -{}", formDocReq);

		final String query = "SELECT * FROM fn_update_transport_request_document(:p_indicator,:p_id,:p_form_no,:p_document_type,:p_original_file_name,:p_original_file_extn,:p_original_file_size,:p_encrypted_file_guid,:p_file_storage_ind,:p_uploaded_by)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", formDocReq.getIndicator());
		params.put("p_id", formDocReq.getId());
		params.put("p_form_no", formDocReq.getFormNo());
		params.put("p_document_type", formDocReq.getDocumentType());
		params.put("p_original_file_name", formDocReq.getOriginalFileName());
		params.put("p_original_file_extn", formDocReq.getOriginalFileExtn());

		if (StringUtils.isNotEmpty(formDocReq.getOriginalFileSize())) {
			params.put("p_original_file_size", new BigDecimal(String.valueOf(formDocReq.getOriginalFileSize())));
		} else {
			params.put("p_original_file_size", 0);
		}

		params.put("p_encrypted_file_guid", StringUtils.replace(formDocReq.getEncryptedFileGuid(), ".txt", ""));
		params.put("p_file_storage_ind", formDocReq.getFileStorageInd());

		if (StringUtils.isNotEmpty(formDocReq.getLoggedInUser())) {
			params.put("p_uploaded_by", AES.decrypt(formDocReq.getLoggedInUser(), Constant.SALT_AES));
		} else {
			params.put("p_uploaded_by", 0);
		}

		try {
			List<DocumentUpdateResp> updatedList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new DocumentUpdateResp(rs.getLong("tag_id"), rs.getString("updated_on")));

			logger.debug("Record updated successfully...");

			return updatedList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_update_transport_request_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FileDetails> getBudgetTransferFileDetails(long id, long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_budget_transfer_document with parameter(s): -{}", "");

		final String query = "SELECT * FROM fn_get_budget_transfer_document(:p_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", id);
		params.put("p_form_no", formNo);

		try {

			List<FileDetails> documentList = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new FileDetails(rs.getLong("id"), rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getInt("document_type"), rs.getString("original_file_name"),
							rs.getString("original_file_extn"), rs.getDouble("original_file_size"),
							rs.getString("encrypted_file_guid"), rs.getString("file_storage_ind"),
							rs.getString("uploaded_on"), rs.getLong("uploaded_by"), rs.getString("uploaded_by_name"),
							rs.getString("subfolder")));

			logger.debug("Record fetched successfully, calling fn_get_budget_transfer_document. Total records: {}",
					documentList.size());

			return documentList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database: {} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FileDetails> getTransportRequestFileDetails(long id, long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_transport_request_document with parameter(s): -{}", "");

		final String query = "SELECT * FROM fn_get_transport_request_document(:p_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", id);
		params.put("p_form_no", formNo);

		try {

			List<FileDetails> documentList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new FileDetails(rs.getLong("id"), rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getInt("document_type"), rs.getString("original_file_name"),
							rs.getString("original_file_extn"), rs.getDouble("original_file_size"),
							rs.getString("encrypted_file_guid"), rs.getString("file_storage_ind"),
							rs.getString("uploaded_on"), rs.getLong("uploaded_by"), rs.getString("uploaded_by_name"),
							""));

			logger.debug("Record fetched successfully. Total records: {}", documentList.size());

			return documentList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_get_transport_request_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public String deleteExtraCompDocumentAndData(DeleteDocumentReq formDocReq) throws SQLException {
		logger.debug("Calling db function fn_delete_extracomp_document_and_data with parameter(s): -{}", formDocReq);

		final String query = "SELECT * FROM fn_delete_extracomp_document_and_data(:p_form_no,:p_document_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formDocReq.getFormNo());
		params.put("p_document_id", formDocReq.getActionFormDocId());
		String result = "";

		try {
			result = jdbcTemplateActionForm.queryForObject(query, params, String.class);

			logger.debug("Record updated successfully...");

			return result;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_delete_extracomp_document_and_data: {} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public String deleteAllDocumentData(long formNo, int documentType) throws SQLException {
		logger.debug("Calling db function fn_delete_all_document with parameter(s):formNo -{},documentType {}", formNo,
				documentType);

		final String query = "SELECT * FROM fn_delete_all_document(:p_form_no,:p_document_type)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		params.put("p_document_type", documentType);
		String result = "";

		try {
			result = jdbcTemplateActionForm.queryForObject(query, params, String.class);

			logger.debug("Record updated successfully...");

			return result;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_delete_all_document: {} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
