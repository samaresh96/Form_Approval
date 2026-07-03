/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.unit.DataSize;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.response.DeleteDocResponse;
import com.form.approval.routing.response.DocumentUpdateResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.response.S3UploadResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class FileUploadServiceImpl implements IFileUploadService {

	private final Logger logger = LogManager.getLogger(FileUploadServiceImpl.class);

	private Utility utility;
	private FileUploadRepo fileUploadRepo;

	@Autowired
	public FileUploadServiceImpl(final Utility utility, FileUploadRepo fileUploadRepo) {
		this.utility = utility;
		this.fileUploadRepo = fileUploadRepo;
	}

	@Override
	public FormDocumentReq uploadAndParseFile(MultipartFile file, FormDocumentReq formDocReq) {// NOSONAR
		logger.debug("Request for uploadAndParseFile: \n{}",
				utility.printJson(formDocReq) != null ? utility.printJson(formDocReq) : formDocReq);
		FormDocumentReq response = new FormDocumentReq();

		String uplodedFileName = "";
		String fileStorageInd = "";
		String formSubfolder = "";
		boolean isCompressed = false;
		FormSubFolderResp subObj = new FormSubFolderResp();
		try {
			if (Objects.isNull(file) || file.isEmpty()) {
				logger.info(Constant.getMessageMap().get(Constant.FUA_FSE));
				response.setMessage(Constant.getMessageMap().get(Constant.FUA_FSE));
				response.setSuccess(false);
				return response;
			}

			Map<String, String> configKeyValuesForF = utility
					.getConfigList("FPATH," + "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,"
							+ "FILEUPLOAD," + "FILEEXTN,FILEMSZ,FILECOM,FILETMPL");
			// zip facility withdrawn in file upload/download
			configKeyValuesForF.put("FILECOM", "false");

			String fileUploadType = configKeyValuesForF.get("FILEEXTN");

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());

			if (StringUtils.isNotEmpty(StringUtils.strip(fileUploadType))
					&& !StringUtils.containsIgnoreCase(fileUploadType, extension)) {

				String msg = StringUtils.replace(Constant.getMessageMap().get(Constant.FUA_CUF), "<FILE_TYPES>",
						fileUploadType);
				logger.info(msg);
				return new FormDocumentReq(false, msg);
//					Supported formats for uploads are <FILE_TYPES>.
			}
			/**
			 * Do not delete date 25/02/2026 if
			 * (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"), "true")) {
			 * isCompressed = true; }
			 */

			long fileSizeByte = file.getSize();
			long maxPermissibleSize = DataSize.parse(configKeyValuesForF.get("FILEMSZ")).toBytes();

			if (maxPermissibleSize > 0 && fileSizeByte > maxPermissibleSize) {
				String mesg = StringUtils.replace(Constant.getMessageMap().get(Constant.FUA_FSEX), "{size}",
						String.valueOf(configKeyValuesForF.get("FILEMSZ")));
				logger.info(mesg);
				return new FormDocumentReq(false, mesg);
			}

			List<FormSubFolderResp> subFolderResp = fileUploadRepo.getFormSubfolder(formDocReq.getFormId());
			subObj = CollectionUtils.size(subFolderResp) > 0 ? subFolderResp.get(0) : new FormSubFolderResp();
			formSubfolder = subObj.getSubFolder();

			String encryptionPass = utility.getDocEncPass(String.valueOf(formDocReq.getFormNo()),
					String.valueOf(formDocReq.getFormId()));

			UUID guid = UUID.randomUUID();
			uplodedFileName = StringUtils.replace(guid.toString(), "-", "") + ".txt";

			fileStorageInd = configKeyValuesForF.get("FILEUPLOAD");// Value will be S OR F

			response.setFormNo(formDocReq.getFormNo());
			response.setFormId(formDocReq.getFormId());
			response.setDocumentType(formDocReq.getDocumentType() == 0 ? 1 : formDocReq.getDocumentType());
			response.setOriginalFileName(formDocReq.getOriginalFileName());
			response.setOriginalFileExtn(extension);
			response.setOriginalFileSize(String.valueOf(fileSizeByte));
			response.setEncryptedFileGuid(uplodedFileName);
			response.setFileStorageInd(fileStorageInd);
			response.setLoggedInUser(formDocReq.getLoggedInUser());
			if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "CFRM")) {
				response.setId(formDocReq.getId());
			}

			response.setIndicator("I");
			if (StringUtils.equalsIgnoreCase(fileStorageInd, "S")) {

				String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");

				if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
					s3SubFolder += "/" + formSubfolder;
				}

				S3UploadResponse responseS3 = utility.uploadBase64FileToS3(file, configKeyValuesForF.get("S3ACCESSKEY"),
						configKeyValuesForF.get("S3SECRETKEY"), configKeyValuesForF.get("S3LIBBKTNAME"), s3SubFolder,
						configKeyValuesForF.get("S3BUCKETREGION"), uplodedFileName, isCompressed, encryptionPass,
						guid.toString(), configKeyValuesForF.get("FILETMPL"));

				if (responseS3.isSuccess()) {
					response.setEncryptedFileGuid(responseS3.getGuid());
					formDocReq.setIndicator("I");

					List<DocumentUpdateResp> updateId;

					// Create record in form document send response object as parameter to the db
					if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "CFRM")) {
						updateId = fileUploadRepo.updateBudgetTransferFormDocument(response);
					} else if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "TRRF")) {
						updateId = fileUploadRepo.updateTransportationRequestFormDocument(response);
					} else {
						updateId = fileUploadRepo.updateActionFormDocument(response);
					}

					// function
					response.setId(updateId.get(0).getId());
					response.setUploadedOn(updateId.get(0).getUpdatedOn());

				}
				response.setSuccess(responseS3.isSuccess());
				response.setMessage(responseS3.isSuccess() ? Constant.getMessageMap().get(Constant.FUA_FUS)
						: Constant.getMessageMap().get(Constant.FUA_UUF));
				logger.info("Unable to upload file.");
				return response;

			} else {

				File localFile = new File(configKeyValuesForF.get("FPATH") + File.separator + formSubfolder
						+ File.separator + uplodedFileName);

				File encryptedFile = utility.getProtectedZipFile(file, encryptionPass, guid.toString(),
						configKeyValuesForF.get("FILETMPL"));
				String base64Doc = utility.getBase64EncDoc(encryptedFile);

				utility.createDirIfNotExists(localFile.getParentFile());
				FileUtils.writeStringToFile(localFile, base64Doc, StandardCharsets.UTF_8);

				/** utility.permitFileAndFolder(localFile); */

				/**
				 * Do not delete this code date 29/01/2026 if
				 * (StringUtils.equalsIgnoreCase(compress, "true")) { File compressedFile = new
				 * File( configKeyValuesForF.get("FPATH") + File.separator + localFile.getName()
				 * + ".gz"); utility.compressGZIP(localFile, compressedFile);
				 * 
				 * utility.permitFileAndFolder(localFile); FileUtils.deleteQuietly(localFile);
				 * 
				 * }
				 */

				utility.permitFileAndFolder(localFile);
				FileUtils.deleteQuietly(encryptedFile);

				formDocReq.setIndicator("I");

				List<DocumentUpdateResp> updateId;

				// Create record in form document send response object as parameter to the db
				if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "CFRM")) {
					updateId = fileUploadRepo.updateBudgetTransferFormDocument(response);
				} else if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "TRRF")) {
					updateId = fileUploadRepo.updateTransportationRequestFormDocument(response);
				} else {
					updateId = fileUploadRepo.updateActionFormDocument(response);
				}

				// function
				response.setLoggedInUser(formDocReq.getLoggedInUser());
				response.setId(updateId.get(0).getId());
				response.setUploadedOn(updateId.get(0).getUpdatedOn());
			}

			response.setSuccess(true);
			response.setMessage(Constant.getMessageMap().get(Constant.FUA_FUS));
			logger.info("File uploaded successfully.");

		} catch (Exception e) {
			logger.error("Request for uploadAndParseFile: fileName>> {},  Form id>> {}",
					!Objects.isNull(file) ? file.getOriginalFilename() : "", String.valueOf(formDocReq.getFormId()));

			logger.error("Exception occured while uploading file: {}", e.getMessage());

			response.setSuccess(false);

			response.setMessage(Constant.getMessageMap().get(Constant.FUA_UUF));

			try {

				deleteDocumentData((int) response.getId(), uplodedFileName, fileStorageInd, subObj.getDescription(),
						formDocReq.getOriginalFileName(), formSubfolder, true, formDocReq.getAbbreviation());

				logger.info(
						"File deleted successfully for exception on file upload : uplodedFileName-> {},fileStorageInd->{} , form id->{} ,description ->{}",
						uplodedFileName, fileStorageInd, formDocReq.getFormId(), subObj.getDescription());
			} catch (Exception e1) {// NOSONAR
				logger.error("Exception occured while deleting file: {}", e1.getMessage());
			}

			/**
			 * throw new FormApprovalException("Error occured during file upload", "Internal
			 * Server error");
			 */

		}

		logger.debug(response.getMessage());
		return response;

	}

	@Override
	public DeleteDocResponse deleteFormDocument(DeleteDocumentReq deleteDocumentReq) { // NOSONAR

		logger.debug("Request for deleteFormDocument: \n{}",
				utility.printJson(deleteDocumentReq) != null ? utility.printJson(deleteDocumentReq)
						: deleteDocumentReq);

		DeleteDocResponse response = new DeleteDocResponse();
		boolean success = false;
		String result = "";
		try {

			List<FileDetails> documentList = null;

			if (StringUtils.equalsIgnoreCase(deleteDocumentReq.getAbbreviation(), "CFRM")) {
				documentList = fileUploadRepo.getBudgetTransferFileDetails(deleteDocumentReq.getActionFormDocId(),
						deleteDocumentReq.getFormNo());
			} else if (StringUtils.equalsIgnoreCase(deleteDocumentReq.getAbbreviation(), "ECMP")) {
				result = fileUploadRepo.deleteExtraCompDocumentAndData(deleteDocumentReq);
				if (StringUtils.equalsIgnoreCase(result, "1")) {
					documentList = fileUploadRepo.getFileDetails(deleteDocumentReq.getActionFormDocId(),
							deleteDocumentReq.getFormNo());
				} else {

					if (StringUtils.isNotEmpty(result)) {

						Map<String, String> configKeyValuesForF = utility.getConfigList(
								"FPATH,S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,FILECOM");
						for (String obj : result.split(",")) {
							String[] splitMultipleFile = obj.split("~");
							String fileGuid = splitMultipleFile[0];
							String fileStorageInd = splitMultipleFile[1];
							String subFolder = splitMultipleFile[2];
							deleteDocument(fileGuid, fileStorageInd, subFolder, configKeyValuesForF,
									deleteDocumentReq.getFormNo());
						}
					}
					response.setSuccess(true);
					response.setMessage(Constant.getMessageMap().get(Constant.FUA_FDS));
					logger.info("File deleted successfully.");
				}
			} else {
				documentList = fileUploadRepo.getFileDetails(deleteDocumentReq.getActionFormDocId(),
						deleteDocumentReq.getFormNo());
			}

			if (documentList != null && !documentList.isEmpty()) {

				for (FileDetails fd : documentList) {

					DeleteDocResponse deleteResponse = deleteDocumentData((int) fd.getId(), fd.getEncryptedFileGuid(),
							fd.getFileStorageInd(), "", fd.getOriginalFileName(), fd.getSubfolder(), true,
							deleteDocumentReq.getAbbreviation());

					success = deleteResponse.isSuccess();
				}

				response.setSuccess(success);
				response.setMessage(success ? Constant.getMessageMap().get(Constant.FUA_FDS)
						: Constant.getMessageMap().get(Constant.FUA_FDN));
				if (success) {
					logger.info("File deleted successfully.");
				} else {
					logger.info("File deleted not successfully.");
				}
			}

			else {
				if (!StringUtils.equalsIgnoreCase(deleteDocumentReq.getAbbreviation(), "ECMP")) {
					response.setSuccess(false);
					response.setMessage(Constant.getMessageMap().get(Constant.FUA_FDN));
					logger.info("File deleted not successfully.");
				}
			}

			return response;

		} catch (SQLException e) {
			logger.error("Exception occurred while deleting document: {}", e.getMessage(), e);
			response.setSuccess(false);
			response.setMessage(Constant.getMessageMap().get(Constant.FUA_FDN));
			throw new FormApprovalException(e.getMessage(), "Internal Server error", e);
		}
	}

	@Override
	public DeleteDocResponse deleteDocumentData(int actionFormDocId, String fileGuid, String fileStorageInd, // NOSONAR
			String description, String attachFileName, String formSubfolder, boolean isDeleteFromDB,
			String abbreviation) {
		logger.debug("Request for deleteDocumentData: \n{}",
				utility.printJson(actionFormDocId) != null ? utility.printJson(actionFormDocId) : actionFormDocId);
		DeleteDocResponse response = new DeleteDocResponse();
		boolean success = false;

		try {

			Map<String, String> configKeyValuesForF = utility
					.getConfigList("FPATH,S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,FILECOM");
			// zip facility withdrawn in file upload/download
			configKeyValuesForF.put("FILECOM", "false");
			if (isDeleteFromDB) {
				FormDocumentReq formDocReq = new FormDocumentReq();
				formDocReq.setId(actionFormDocId);
				formDocReq.setIndicator("D");
				formDocReq.setAbbreviation(abbreviation);

				List<DocumentUpdateResp> updateId;

				if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "CFRM")) {
					updateId = fileUploadRepo.updateBudgetTransferFormDocument(formDocReq);
				} else if (StringUtils.equalsIgnoreCase(formDocReq.getAbbreviation(), "TRRF")) {
					updateId = fileUploadRepo.updateTransportationRequestFormDocument(formDocReq);
				} else {
					updateId = fileUploadRepo.updateActionFormDocument(formDocReq);
				}

				success = updateId.get(0).getId() > 0;

			}
			String fileName = StringUtils.replace(fileGuid, ".txt", "") + ".txt";
			/**
			 * do not delete if
			 * (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"), "true")) {
			 * fileName += ".gz"; }
			 */

			if (StringUtils.equalsIgnoreCase(fileStorageInd, "S")) {

				String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");

				if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
					s3SubFolder += "/" + formSubfolder;
				}

				utility.deleteS3File(configKeyValuesForF.get("S3ACCESSKEY"), configKeyValuesForF.get("S3SECRETKEY"),
						configKeyValuesForF.get("S3BUCKETREGION"), configKeyValuesForF.get("S3LIBBKTNAME"), s3SubFolder,
						fileName);

			} else {

				if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
					formSubfolder = File.separator + formSubfolder;
				}

				File localFile = new File(configKeyValuesForF.get("FPATH") + formSubfolder + File.separator + fileName);
				try {
					if (localFile.exists()) {
						FileUtils.forceDelete(localFile);
					}
				} catch (Exception e) {// NOSONAR
					logger.error("Exception occured : {}", e.getMessage());
				}

			}
			if (success) {
				response.setSuccess(success);
				response.setMessage(Constant.getMessageMap().get(Constant.FUA_FDS));

			} else {
				response.setSuccess(success);
				response.setMessage(Constant.getMessageMap().get(Constant.FUA_FDN));

			}

		} catch (Exception e) {
			logger.info(
					"Request for deleteDocumentData:  studentRegnDocId>> {} , fileStorageInd>> {}, fileGuid>> {}, description {} , attachFileName>> {}",
					String.valueOf(actionFormDocId), fileStorageInd, fileGuid, description, attachFileName);
			logger.error("Exception occured : {}", e.getMessage());
			throw new FormApprovalException(e.getMessage(), "Internal Server error", e);

		}

		return response;
	}

	public void deleteDocument(String fileGuid, String fileStorageInd, String formSubfolder,
			Map<String, String> configKeyValuesForF, long formNo) {

		String fileName = StringUtils.replace(fileGuid, ".txt", "") + ".txt";

		try {
			// zip facility withdrawn in file upload/download
			configKeyValuesForF.put("FILECOM", "false");

			/**
			 * do not delete if
			 * (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"), "true")) {
			 * fileName += ".gz"; }
			 */
			if (StringUtils.equalsIgnoreCase(fileStorageInd, "S")) {

				String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");

				if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
					s3SubFolder += "/" + formSubfolder;
				}

				utility.deleteS3File(configKeyValuesForF.get("S3ACCESSKEY"), configKeyValuesForF.get("S3SECRETKEY"),
						configKeyValuesForF.get("S3BUCKETREGION"), configKeyValuesForF.get("S3LIBBKTNAME"), s3SubFolder,
						fileName);

			} else {

				File localFile = new File(
						configKeyValuesForF.get("FPATH") + File.separator + formSubfolder + File.separator + fileName);
				try {
					if (localFile.exists()) {
						FileUtils.forceDelete(localFile);
					} else {
						logger.info("File not found for deletion:  FileName>> {},formNo {} ,subfolder name:{}",
								fileName, formNo, formSubfolder);
					}

				} catch (Exception e) {// NOSONAR
					logger.error("Exception occured : {}", e.getMessage());
					throw new FormApprovalException(e.getMessage(), "Internal Server error", e);

				}

			}

		} catch (Exception e) {
			logger.info("Request for deleteDocumentData:  FileName>> {},formNo {},subfolder name:{}", fileName, formNo,
					formSubfolder);
			logger.error("Exception occured : {}", e.getMessage());
			throw new FormApprovalException(e.getMessage(), "Internal Server error", e);

		}

	}

	@Override
	public Resource getFilesForDownload(long id, long formNo, String formAbbreviation) throws SQLException {// NOSONAR
		logger.debug("Request for getFilesForDownload: \n{}",
				utility.printJson(id) != null ? utility.printJson(id) : id);
		boolean isCompressed = false;// NOSONAR

		Map<String, String> configKeyValuesForF = utility
				.getConfigList("FPATH," + "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,"
						+ "FILEUPLOAD," + "FILEEXTN,FILEMSZ,FILECOM,FILETMPL");
		// zip facility withdrawn in file upload/download
		configKeyValuesForF.put("FILECOM", "false");
		/**
		 * Not implemented in upload API do not delete if
		 * (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"), "true")) {
		 * isCompressed = true; }
		 */

		String documentSource;

		List<FileDetails> fileDetails;

		if (StringUtils.equalsIgnoreCase(formAbbreviation, "CFRM")) {
			documentSource = "budgettransfer_document";
			fileDetails = fileUploadRepo.getBudgetTransferFileDetails(id, formNo);

		} else if (StringUtils.equalsIgnoreCase(formAbbreviation, "TRRF")) {
			documentSource = "transportrequest_document";
			fileDetails = fileUploadRepo.getTransportRequestFileDetails(id, formNo);
		} else {
			documentSource = "actionform_document";
			fileDetails = fileUploadRepo.getFileDetails(id, formNo);
		}

		if (fileDetails.isEmpty()) {
			logger.info("No record found in database {} with following info: id>> {}, formNo>>{}", documentSource, id,
					formNo);
			return null;
		}

		String temporaryPath = configKeyValuesForF.get("FILETMPL");

		List<File> downloadableFiles = new ArrayList<>();

		for (FileDetails file : fileDetails) {

			try {

				String encryptionPass = utility.getDocEncPass(String.valueOf(file.getFormNo()),
						String.valueOf(file.getFormId()));

				String storageInd = file.getFileStorageInd();
				String originalExt = file.getOriginalFileExtn();
				String fileGuid = file.getEncryptedFileGuid();
				String originalName = file.getOriginalFileName();

				if (StringUtils.isNotEmpty(StringUtils.strip(storageInd))
						&& StringUtils.isNotEmpty(StringUtils.strip(originalExt))
						&& StringUtils.isNotEmpty(StringUtils.strip(fileGuid))
						&& StringUtils.isNotEmpty(StringUtils.strip(originalName))) {

					fileGuid = fileGuid.replace(".txt", "");

					List<FormSubFolderResp> subFolderResp = fileUploadRepo.getFormSubfolder(file.getFormId());
					FormSubFolderResp subObj = CollectionUtils.size(subFolderResp) > 0 ? subFolderResp.get(0)
							: new FormSubFolderResp();
					String formSubfolder = subObj.getSubFolder();

					if (StringUtils.equalsIgnoreCase(storageInd, "S")) {

						String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");

						if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
							s3SubFolder += "/" + formSubfolder;
						}

						File decodedFile = utility.downloadFromS3AsStream(configKeyValuesForF.get("S3ACCESSKEY"),
								configKeyValuesForF.get("S3SECRETKEY"), configKeyValuesForF.get("S3LIBBKTNAME"),
								s3SubFolder, configKeyValuesForF.get("S3BUCKETREGION"), fileGuid,
								file.getOriginalFileName(), isCompressed,
								file.getEncryptedFileGuid() + "." + file.getOriginalFileExtn(),
								file.getOriginalFileExtn(), encryptionPass, temporaryPath);

						if (decodedFile != null && decodedFile.exists()) {
							downloadableFiles.add(decodedFile);
						} else {
							logger.info("File not decoded: {}", originalName);
						}

					} else {

						File fPath = new File(configKeyValuesForF.get("FPATH") + File.separator + formSubfolder
								+ File.separator + fileGuid + ".txt");

						if (isCompressed) {
							File compressedFilePath = new File(configKeyValuesForF.get("FPATH") + File.separator
									+ formSubfolder + File.separator + fileGuid + ".txt.gz");

							utility.decompressGZIP(compressedFilePath, fPath);
						}

						File decodedFile = utility.decodeAndSaveFile(fPath, temporaryPath,
								file.getEncryptedFileGuid() + "." + file.getOriginalFileExtn());
						if (decodedFile != null) {

							File unzippedFile = utility.getUnzippedFile(decodedFile,
									file.getEncryptedFileGuid() + "." + file.getOriginalFileExtn(),
									file.getOriginalFileName(), file.getOriginalFileExtn(), encryptionPass,
									temporaryPath);

							downloadableFiles.add(unzippedFile);

							try {
								utility.permitFileAndFolder(decodedFile);
								FileUtils.forceDelete(decodedFile);
							} catch (Exception e) {// NOSONAR
								logger.info("File not deleted due to : {} ", e.getMessage());
							}
						} else {
							logger.info("File not decoded: {} ", originalName);
						}

					}

				}

			} catch (Exception e) {
				logger.error("Exception occured while downloading file: {}{}", file.getOriginalFileName(), e);
			}

		}

		Resource r = null;

		try {

			if (!downloadableFiles.isEmpty() && downloadableFiles.size() == 1) {

				r = new UrlResource(downloadableFiles.get(0).toURI());

				try {
					if (!StringUtils.equalsIgnoreCase(FilenameUtils.getExtension(downloadableFiles.get(0).getName()),
							"zip")) {
						String tempZip = FilenameUtils.removeExtension(downloadableFiles.get(0).getAbsolutePath())
								+ ".zip";
						utility.permitFileAndFolder(new File(tempZip));
						FileUtils.deleteQuietly(new File(tempZip));
					}

				} catch (Exception e) {// NOSONAR
					logger.error("Exception occured while downloading file: {}{}", downloadableFiles.get(0),
							e.getMessage());
				}

			}

		} catch (Exception e) {// NOSONAR
			throw new FormApprovalException(e.getMessage(), "Internal server error", e);
		}

		return r;

	}
}
