package com.form.approval.routing.utilities;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.form.approval.routing.response.AttachFileResp;

class Zip4jUtilityAttachFileTest<Zip4jFile> {

	@TempDir
	File tempDir;

	private AttachFileResp buildFile(File file, int docType, String rename) {
		AttachFileResp resp = new AttachFileResp();
		resp.setDownloadedFile(file);
		resp.setDocumentType(docType);
		resp.setRenameFile(rename);
		return resp;
	}

	@Test
	void testZipMultipleFiles_attachFiles_success_normalAndApprovalFlow() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File f1 = new File(tempDir, "file1.txt");
		File f2 = new File(tempDir, "file2.txt");

		Files.write(f1.toPath(), "data1".getBytes(StandardCharsets.UTF_8));
		Files.write(f2.toPath(), "data2".getBytes(StandardCharsets.UTF_8));

		AttachFileResp a1 = buildFile(f1, 1, "rename1.txt"); // normal branch
		AttachFileResp a2 = buildFile(f2, 3, "rename2.txt"); // approval branch

		Map<String, String> config = new HashMap<>();
		config.put("ALL_ATCH_SUB_FOLDER_APVR", "APVR_FOLDER");

		File result = utility.zipMultipleFiles(Arrays.asList(a1, a2), tempDir.getAbsolutePath(), "output.zip",
				"SUBFOLDER", config);

		assertTrue(result.exists());
		assertTrue(result.length() > 0);

		// verify zip entries
		try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(result.toPath()))) {
			ZipEntry entry;
			boolean found1 = false;
			boolean found2 = false;

			while ((entry = zis.getNextEntry()) != null) {
				if (entry.getName().contains("SUBFOLDER") && entry.getName().contains("rename1.txt")) {
					found1 = true;
				}
				if (entry.getName().contains("APVR_FOLDER") && entry.getName().contains("rename2.txt")) {
					found2 = true;
				}
			}

			assertTrue(found1);
			assertTrue(found2);
		}

		// verify deletion happened
		assertFalse(f1.exists());
		assertFalse(f2.exists());
	}

	@Test
	void testZipMultipleFiles_skipsInvalidFiles() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File valid = new File(tempDir, "valid.txt");
		Files.write(valid.toPath(), "ok".getBytes(StandardCharsets.UTF_8));

		File missing = new File(tempDir, "missing.txt");

		File dir = new File(tempDir, "dir");
		dir.mkdirs();

		AttachFileResp a1 = buildFile(valid, 1, "v.txt");
		AttachFileResp a2 = buildFile(missing, 1, "m.txt");
		AttachFileResp a3 = buildFile(dir, 1, "d.txt");

		Map<String, String> config = new HashMap<>();
		config.put("ALL_ATCH_SUB_FOLDER_APVR", "APVR");

		File result = utility.zipMultipleFiles(Arrays.asList(a1, a2, a3), tempDir.getAbsolutePath(), "out.zip", "SUB",
				config);

		assertTrue(result.exists());

		try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(result.toPath()))) {
			ZipEntry entry = zis.getNextEntry();
			assertNotNull(entry);
			assertTrue(entry.getName().contains("valid.txt"));
		}
	}

	@Test
	void testZipMultipleFiles_emptyList() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		Map<String, String> config = new HashMap<>();
		config.put("ALL_ATCH_SUB_FOLDER_APVR", "APVR");

		File result = utility.zipMultipleFiles(Arrays.asList(), tempDir.getAbsolutePath(), "empty.zip", "SUB", config);

		assertTrue(result.exists());

		try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(result.toPath()))) {
			assertNull(zis.getNextEntry());
		}
	}

	@Test
	void testZipMultipleFiles_basic_success() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File f1 = new File(tempDir, "a.txt");
		File f2 = new File(tempDir, "b.txt");

		Files.write(f1.toPath(), "A".getBytes(StandardCharsets.UTF_8));
		Files.write(f2.toPath(), "B".getBytes(StandardCharsets.UTF_8));

		File zipOut = new File(tempDir, "out.zip");

		File result = utility.zipMultipleFiles(Arrays.asList(f1, f2), zipOut.getAbsolutePath());

		assertNotNull(result);
		assertTrue(result.exists());
		assertTrue(result.length() > 0);
	}

	@Test
	void testCompressWithPassword_nonZipFile_success() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File file = new File(tempDir, "file.txt");
		Files.write(file.toPath(), "Hello".getBytes(StandardCharsets.UTF_8));

		File result = utility.compressWithPassword(file, "pass123", tempDir.getAbsolutePath());

		assertNotNull(result);
		assertTrue(result.exists());
		assertTrue(result.getName().endsWith(".zip"));
	}

	@Test
	void testCompressWithPassword_zipFile_branch() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File zipInput = new File(tempDir, "input.zip");
		Files.write(zipInput.toPath(), "dummy".getBytes()); // fake zip

		File result = utility.compressWithPassword(zipInput, "pass123", tempDir.getAbsolutePath());

		assertNotNull(result);
		assertTrue(result.exists());
	}

	@Test
	void testDecompressWithPassword_normalFile_branch() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File zipFile = new File(tempDir, "file.zip");
		Files.write(zipFile.toPath(), "dummy".getBytes());

		File result = utility.decompressWithPassword(zipFile, "file.txt", "renamed.txt", "txt", "pass123",
				tempDir.getAbsolutePath());

		assertNotNull(result);
	}

	@Test
	void testDecompressWithPassword_zipInsideZip_branch() throws Exception {
		Zip4jUtility utility = new Zip4jUtility();

		File zipFile = new File(tempDir, "file.zip");
		Files.write(zipFile.toPath(), "dummy".getBytes());

		File result = utility.decompressWithPassword(zipFile, "inner.zip", "renamed.zip", "zip", "pass123",
				tempDir.getAbsolutePath());

		assertNotNull(result);
	}

}