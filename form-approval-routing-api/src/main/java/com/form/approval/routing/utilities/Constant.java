/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.utilities;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * 
 * Date: 06-Dec-2022
 * Class: Constant.java
 * Purpose: Constant class use for any constant value set.
 *
 */
public class Constant {
	private Constant() {

	}

	private static String senderMail;

	public static String getSenderMail() {
		return senderMail;
	}

	public static void setSenderMail(String senderMail) {
		Constant.senderMail = senderMail;
	}

	public static final String SALT_AES = "WhsyhWoVw3nVNx3G";
	public static final String SALT_AES_FOR_IMPERSONATE = "141adasoftware00";

	public static final String ZIP_ENCRYPTION_PASSWORD = "Plikster$Faptzel";// NOSONAR

	public static final String LINE_BREAK = "<br/>";
//	public static Map<String, String> MESSAGE_MAP = new LinkedHashMap<String, String>();// NOSONAR
	private static final ThreadLocal<Map<String, String>> MESSAGE_MAP = ThreadLocal.withInitial(LinkedHashMap::new);

	public static final String UUD_API = "UUD";

	public static final String UUD_RUS = "RUS";
	public static final String UUD_UTU = "UTU";
	public static final String UUD_UAE = "UAE";
	public static final String OTPR_UTUR = "UTUR";
	public static final String OTPR_RUS = "RUS";
	public static final String OTPR_RDS = "RDS";
	public static final String OTPR_DUR = "DUR";
	public static final String OTPR_EEO = "EEO";
	public static final String OTPR_UNR = "UNR";

	public static final String RIFO_GARD = "GARD";
	public static final String GARD_RFS = "RFS";
	public static final String GARD_RNS = "RNS";

	// Actionform API

	public static final String ACFO_GPFI = "GPFI";
	public static final String GPFI_RFS = "RFS";
	public static final String GPFI_RNS = "RNS";

	public static final String ACFO_UPFD = "UPFD";
	public static final String UPFD_RUS = "RUS";
	public static final String UPFD_UUF = "UUF";

	public static final String ACFO_UCFD = "UCFD";
	public static final String UCFD_RUS = "RUS";
	public static final String UCFD_UUF = "UUF";

	public static final String ACFO_GCFI = "GCFI";
	public static final String GCFI_RFS = "RFS";
	public static final String GCFI_RNS = "RNS";

	public static final String ACFO_GFI = "GFI";
	public static final String GFI_RFS = "RFS";
	public static final String GFI_RNS = "RNS";

	public static final String ACFO_CAF = "CAF";
	public static final String CAF_RIS = "RIS";
	public static final String CAF_UIR = "UIR";

	public static final String ACFO_GAF = "GAF";
	public static final String GAF_ANF = "ANF";

	public static final String ACFO_UAFS = "UAFS";
	public static final String UAFS_RUS = "RUS";
	public static final String UAFS_RAS = "RAS";
	public static final String UAFS_RDS = "RDS";
	public static final String UAFS_RRS = "RRS";
	public static final String UAFS_UUR = "UUR";

	public static final String ACFO_GAFC = "GAFC";
	public static final String ACFO_RFS = "RFS";
	public static final String ACFO_RNS = "RNS";

	// Actionform API end

	public static final String RIFO_RRAD = "RRAD";
	public static final String RRAD_RUS = "RUS";
	public static final String RRAD_UUF = "UUF";

	public static final String RIFO_GURI = "GURI";
	public static final String GURI_RFS = "RFS";
	public static final String GURI_RNS = "RNS";

	public static final String RIFO_GURD = "GURD";
	public static final String GURD_RFS = "RFS";
	public static final String GURD_RNS = "RNS";

	public static final String RIFO_UURD = "UURD";
	public static final String UURD_RUS = "RUS";
	public static final String UURD_UUF = "UUF";

	public static final String UUD_GUI = "GUI";
	public static final String GUI_RFS = "RFS";
	public static final String GUI_RNS = "RNS";

	public static final String LOG = "LOG";
	public static final String LOG_LGS = "LGS";
	public static final String LOG_UNG = "UNG";
	public static final String LOG_WUSR = "WUSR";
	public static final String LOG_WPSW = "WPSW";
	public static final String LOG_NTR = "NTR";
	public static final String LOG_DSL = "DSL";

	public static final String OTP_API = "OTP";
	public static final String OTP_MAT = "MAT";
	public static final String OTP_NMC = "NMC";

	public static final String UUF_API = "UUF";
	public static final String UUF_RUS = "RUS";
	public static final String UUF_UNU = "UUF";

	public static final String USER_REC_FOUND_REF = "UPSR";
	public static final String USR_LGS = "RFS";
	public static final String USR_UNG = "RNF";
	public static final String UPSR_ENR = "ENR";

	public static final String OPR_API_REF = "OPR";
	public static final String OPR_RUS = "RUS";
	public static final String OPR_RNF = "RNF";
	public static final String OPR_UTUR = "UTUR";
	public static final String AUTHENTICATION_REQUIRED = "SNDMLRAUTH";

	public static final String UGFD_API = "UGFD";
	public static final String UGFD_RUS = "RUS";
	public static final String UGFD_UNU = "UTU";

	public static final String UGRNTFD_API = "UGRNTFD";
	public static final String UGRNTFD_RUS = "RUS";
	public static final String UGRNTFD_UNU = "UTU";

	public static final String UPMTFD_API = "UPMTFD";
	public static final String UPMTFD_RUS = "RUS";
	public static final String UPMTFD_UNU = "UTU";

	public static final String ECFO_GECFI = "GECFI";
	public static final String GECFI_RFS = "RFS";
	public static final String GECFI_RNS = "RNS";

	public static final String ECFO_UECFD = "UECFD";
	public static final String UECFD_RUS = "RUS";
	public static final String UECFD_UTU = "UTU";

	public static final String PIFO_GPFI = "GPMTFI";
	public static final String GPMTFI_RFS = "RFS";
	public static final String GPMTFI_RNS = "RNS";

	public static final String CONT_GCA = "GCA";
	public static final String GCA_RFS = "RFS";
	public static final String GCA_RNS = "RNS";

	public static final String MAIL_CONFIG_KEYS = "SNDMLR,SNDMLRPSW,SNDMLRAUTH,SNDMLRPORT,SNDMLRHOST,TEMP_PATH,FILETMPL,TRRF_SBM_ET,TRRF_SBM_ES,TRRF_APRV_ET,TRRF_APRV_ES,TRRF_FN_ET,TRRF_FN_ES,TRRF_REJ_ET,TRRF_REJ_ES,TEMPL_PATH,TRRF_QTCN_ES,TRRF_QTCN_ET,TRRF_CCAN_ES,TRRF_CCAN_ET,MAIL_SEND_FEP,MAIL_ATTACH_FORM,MAIL_ATTACH_DOC,SNDML_ZIP_FN,SNDML_UNZIP_FN,SNDML_FORM_TXT";

	public static final String SNDMLRAUTH = "SNDMLRAUTH";
	public static final String EMAIL_HOST = "SNDMLRHOST";
	public static final String EMAIL_PORT = "SNDMLRPORT";
	public static final String SENDER_MAIL = "SNDMLR";
	public static final String SENDER_MAIL_PAS = "SNDMLRPSW";
	public static final String MAIL_TEMPLATE_PATH = "TEMPL_PATH";

	public static final String APPROVAL_MAIL_SUBJECT = "PFAMailSubject";
	public static final String MAIL_TEMPLATE = "REGS_ET";
	public static final String DATABASE_ERROR_CODE = "Database Error";
	public static final String DATABASE_ERROR_MSG = "Oops. It seems that the Server is Down";
	public static final String DATE_FORMAT = "MM/dd/yyyy";

	public static final String SUBMITFAPPROVAL_MAIL_TEMPLATE = "PFAMailTemplate";

	public static final String SND_CONF = "TRRF_SBM_ES,TRRF_SBM_ET,TRRF_APRV_ES,TRRF_APRV_ET,TRRF_REJ_ES,TRRF_APRV_ET,MAILSENDIND,CFRM_SBM_ES,CFRM_SBM_ET,CFRM_APRV_ES,CFRM_APRV_ET,CFRM_FN_ES,CFRM_FN_ET,CFRM_REJ_ES,CFRM_REJ_ET,GNRL_SBM_ES,GNRL_SBM_ET,GNRL_APRV_ES,GNRL_APRV_ET,GNRL_FN_ES,GNRL_FN_ET,GNRL_REJ_ES,GNRL_REJ_ET,PSNL_SBM_ES,PSNL_SBM_ET,PSNL_APRV_ES,PSNL_APRV_ET,PSNL_FN_ES,PSNL_FN_ET,PSNL_REJ_ES,PSNL_REJ_ET,TRVL_SBM_ES,TRVL_SBM_ET,TRVL_APRV_ES,TRVL_APRV_ET,TRVL_FN_ES,TRVL_FN_ET,TRVL_REJ_ES,TRVL_REJ_ET,GRNT_SBM_ES,GRNT_SBM_ET,GRNT_APRV_ES,GRNT_APRV_ET,GRNT_FN_ES,GRNT_FN_ET,GRNT_REJ_ES,GRNT_REJ_ET,PRCH_SBM_ES,PRCH_SBM_ET,PRCH_APRV_ES,PRCH_APRV_ET,PRCH_FN_ES,PRCH_FN_ET,PRCH_REJ_ES,PRCH_REJ_ET,CONT_SBM_ES,CONT_SBM_ET,CONT_APRV_ES,CONT_APRV_ET,CONT_FN_ES,CONT_FN_ET,CONT_REJ_ES,CONT_REJ_ET,PYMS_SBM_ES,PYMS_SBM_ET,PYMS_APRV_ES,PYMS_APRV_ET,PYMS_FN_ES,PYMS_FN_ET,PYMS_REJ_ES,PYMS_REJ_ET,ECMP_SBM_ES,ECMP_SBM_ET,ECMP_APRV_ES,ECMP_APRV_ET,ECMP_FN_ES,ECMP_FN_ET,ECMP_REJ_ES,ECMP_REJ_ET,CNVF_SBM_ES,CNVF_SBM_ET,CNVF_APRV_ES,CNVF_APRV_ET,CNVF_FN_ES,CNVF_FN_ET,CNVF_REJ_ES,CNVF_REJ_ET";

	public static final String MAILSENDIND = "MAILSENDIND";
	public static final String LP_HTML = "LP_HTML";
	public static final String REQ_EPT = "REQ_EPT";
	public static final String REQ_PDF = "REQ_PDF";
	public static final String REQ_ES = "REQ_ES";
	public static final String SBMMAILTO = "SBMMailTO";
	public static final String SBMMAILCC = "SBMMailCC";
	public static final String REQ_AUTHENTICATION_REQUIRED = "SNDMAILAUTH";
	public static final String REQ_EMAIL_HOST = "SNDMAILHOST";
	public static final String REQ_EMAIL_PORT = "SNDMAILPORT";
	public static final String REQ_SENDER_MAIL = "SNDMAIL";
	public static final String REQ_SENDER_MAIL_PSW = "SNDMAILPSW";

	// Use for FileUpload API
	public static final String FUA_API = "FUA";
	public static final String FUA_FSE = "FSE";
	public static final String FUA_CUF = "CUF";
	public static final String FUA_FSEX = "FSEX";
	public static final String FUA_FUS = "FUS";
	public static final String FUA_UUF = "UUF";
	public static final String FUA_SUBA = "SUBA";
	public static final String FUA_FDS = "FDS";
	public static final String FUA_FDN = "FDN";

	// update travel form details
	public static final String UTF_API = "UTF";
	public static final String UTF_RUS = "RUS";
	public static final String UTF_UTU = "UTU";

	// update personal form details
	public static final String UPF_API = "UPF";
	public static final String UPF_RUS = "RUS";
	public static final String UPF_UTU = "UTU";

	// budget transfer
	public static final String BTF_GBTF = "GBTF";
	public static final String GBTF_RFS = "RFS";
	public static final String GBTF_RNS = "RNS";

	public static final String BTF_GBTI = "GBTI";
	public static final String GBTI_RFS = "RFS";
	public static final String GBTI_RNS = "RNS";

	public static final String BTF_UBF = "UBF";
	public static final String UBF_RUS = "RUS";
	public static final String UBF_UTU = "UTU";
	public static final String UBF_FSS = "FSS";

	public static final String BTF_CBF = "CBF";
	public static final String CBF_RIS = "RIS";
	public static final String CBF_UIR = "UIR";

	public static final String BTF_UBTF = "UBTF";
	public static final String UBTF_RUS = "RUS";
	public static final String UBTF_RAS = "RAS";
	public static final String UBTF_RDS = "RDS";
	public static final String UBTF_RRS = "RRS";
	public static final String UBTF_UUR = "UUR";

	// Manage Location
	public static final String LC_GLI = "GLI";
	public static final String GLI_RFS = "RFS";
	public static final String GLI_RNS = "RNS";

	public static final String LC_GLD = "GLD";
	public static final String GLD_RFS = "RFS";
	public static final String GLD_RNS = "RNS";

	public static final String LC_ULD = "ULD";
	public static final String ULD_RUS = "RUS";
	public static final String ULD_UTU = "UTU";
	public static final String ULD_LAE = "LAE";

	public static final String TRF_GTRFI = "GTRFI";
	public static final String GTRFI_RFS = "RFS";
	public static final String GTRFI_RNS = "RNS";

	public static final String TRF_GDI = "GDI";
	public static final String GDI_RFS = "RFS";
	public static final String GDI_RNS = "RNS";

	public static final String TRF_GDD = "GDD";
	public static final String GDD_RTS = "RTS";
	public static final String GDD_RFS = "RFS";
	public static final String GDD_RNS = "RNS";

	public static final String TRF_GTFD = "GTFD";
	public static final String GTFD_RFS = "RFS";
	public static final String GTFD_RNS = "RNS";

	public static final String TRF_UTRFD = "UTRFD";
	public static final String UTRFD_RUS = "RUS";
	public static final String UTRFD_UTU = "UTU";
	public static final String UTRFD_FSS = "FSS";

	public static final String TRF_CTF = "CTF";
	public static final String CTF_RIS = "RIS";
	public static final String CTF_UIR = "UIR";

	public static final String TRF_UTFS = "UTFS";
	public static final String UTFS_RUS = "RUS";
	public static final String UTFS_RAS = "RAS";
	public static final String UTFS_RDS = "RDS";
	public static final String UTFS_RRS = "RRS";
	public static final String UTFS_UUR = "UUR";

	public static final String AFU_API = "AFU";
	public static final String AFU_RUS = "RUS";
	public static final String AFU_UTU = "UTU";
	public static final String AFU_FSS = "FSS";

	public static final String TRF_UDD = "UDD";
	public static final String UDD_RUS = "RUS";
	public static final String UDD_UTU = "UTU";
	public static final String UDD_DDE = "DDE";

	public static final String TRF_GTQD = "GTQD";
	public static final String GTQD_RFS = "RFS";
	public static final String GTQD_RNS = "RNS";

	public static final String TRF_GQI = "GQI";
	public static final String GQI_RFS = "RFS";
	public static final String GQI_RNS = "RNS";

	public static final String TRF_GTCD = "GTCD";
	public static final String GTCD_RFS = "RFS";
	public static final String GTCD_RNS = "RNS";

	public static final String TRF_UQD = "UQD";
	public static final String UQD_RUS = "RUS";
	public static final String UQD_UTU = "UTU";

	public static final String RPC_GRI = "GRI";
	public static final String GRI_RFS = "RFS";
	public static final String GRI_RNS = "RNS";
	public static final String WINDOWS_1250_CHAR_SET = "Windows-1250";

	public static final String ULG_API = "ULG";
	public static final String ULG_AFUF = "AFUF";
	public static final String ULG_AFPF = "AFPF";
	public static final String ULG_AFUP = "AFUP";
	public static final String ULG_LGNS = "LGNS";

	public static final String DEC_API = "DEC";
	public static final String DEC_ECDF = "ECDF";
	public static final String DEC_ECDA = "ECDA";

	public static final String TRF_GCCD = "GCCD";
	public static final String GCCD_RUS = "RUS";
	public static final String GCCD_UUR = "UUR";

	// Pending Status for report
	public static final String DEC_PNDG = "PNDG";

	// Transport request header name
	public static final String DEC_TRIDL = "TRIDL";
	public static final String DEC_TRBCL = "TRBCL";

	public static final String OPRA_REG = "OPR";

	public static final String TAB = "	";// NOSONAR

	// utility
	public static final String APP_CONFIG_API_REF = "APP";
	public static final String APP_EMP_DTL_API_REF = "EDP";
	public static final String APP_AAM = "AAM";
	public static final String APP_NTE = "NTE";
	public static final String APP_RFS = "RFS";
	public static final String APP_NRF = "NRF";
	public static final String APP_SIM = "SIM";

	public static final String FN_EMAIL_FOR_FORM_IDS = "1,2,3,4,5,6,7,8";// NOSONAR

	// Api Connectivity Form
	public static final String CFCO_GCFD = "GCFD";
	public static final String GCFD_RFS = "RFS";
	public static final String GCFD_RNS = "RNS";

	public static final String CFCO_GCI = "GCI";
	public static final String GCI_RFS = "RFS";
	public static final String GCI_RNS = "RNS";

	public static final String CFCO_UCF = "UCF";
	public static final String UCF_RUS = "RUS";
	public static final String UCF_UTU = "UTU";
	public static final String UCF_FSS = "FSS";
	public static final String CFCO_UCFS = "UCFS";
	public static final String UCFS_RUS = "RUS";
	public static final String UCFS_RAS = "RAS";
	public static final String UCFS_RDS = "RDS";
	public static final String UCFS_RRS = "RRS";
	public static final String UCFS_UUR = "UUR";
	public static final String CFCO_CCF = "CCF";
	public static final String CCF_RIS = "RIS";
	public static final String CCF_UIR = "UIR";
	public static final String UREG_URL_SUFFIX = "USER_URL_SUFFIX";

	public static final String URG_API = "URG";
	public static final String URG_SUS = "SUS";
	public static final String URG_SUR = "SUR";
	public static final String URG_FEM = "FEM";
	public static final String URG_WOTP = "WOTP";
	public static final String URG_FPRS = "FPRS";
	public static final String URG_SUCS = "SUCS";

	public static final String CONFIG_MAIL = "TEMPL_PATH,USER_EMAIL_TMPL,REG_EMAIL_SUB,REG_USER_LINK,USER_URL_SUFFIX,APPLN_ABRV,FRGT_PW_EMAIL_TMPL,FRGT_PW_EMAIL_SUB,FRGT_PW_LINK,USER_EMAIL_RGSTRD_TMPL,FRGT_PW_USER_LINK,FRGT_PW_USER_EMAIL_SUB,FRGT_PW_USER_EMAIL_TMPL\r\n"
			+ ",SNDMLRPSW,SNDMLRAUTH,SNDMLRPORT,SNDMLRHOST,SNDMLR,APPLN_ABRV,TEMPL_PATH,FRGT_PW_USER_EMAIL_TMPL,FRGT_PW_USER_EMAIL_SUB";

	public static Map<String, String> getMessageMap() {
		return MESSAGE_MAP.get();
	}

	public static void setMessageMap(Map<String, String> messageMap) {
		MESSAGE_MAP.set(messageMap);
	}
}
